package uz.nchat.server.chat;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import uz.nchat.server.auth.UserAccountRepository;

import java.util.List;

@Service
@Transactional
public class ConversationService {
    private final ConversationRepository conversationRepo;
    private final ConversationMemberRepository memberRepo;
    private final UserAccountRepository userRepo;

    public ConversationService(ConversationRepository conversationRepo,
                               ConversationMemberRepository memberRepo,
                               UserAccountRepository userRepo) {
        this.conversationRepo = conversationRepo;
        this.memberRepo = memberRepo;
        this.userRepo = userRepo;
    }

    public ConversationDTO getOrCreatePrivate(Long userId, Long otherUserId) {
        if (userId.equals(otherUserId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot start a chat with yourself");
        }
        requireUser(otherUserId);
        return toDTO(conversationRepo.findPrivate(userId, otherUserId).orElseGet(() -> {
            Conversation c = conversationRepo.save(new Conversation(false, null));
            memberRepo.save(new ConversationMember(c.getId(), userId));
            memberRepo.save(new ConversationMember(c.getId(), otherUserId));
            return c;
        }));
    }

    public ConversationDTO getOrCreatePrivate(Long userId, String otherUsername) {
        Long otherId = userRepo.findByUsername(otherUsername == null ? "" : otherUsername.strip().toLowerCase())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User @" + otherUsername + " not found"))
            .getId();
        return getOrCreatePrivate(userId, otherId);
    }

    public ConversationDTO createGroup(String title, Long creatorId, List<Long> memberIds) {
        if (title == null || title.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Group title is required");
        }
        memberIds.forEach(this::requireUser);
        Conversation c = conversationRepo.save(new Conversation(true, title));
        memberRepo.save(new ConversationMember(c.getId(), creatorId));

        memberIds.stream()
            .distinct()
            .filter(id -> !id.equals(creatorId))
            .forEach(id -> memberRepo.save(new ConversationMember(c.getId(), id)));
        return toDTO(c);
    }

    @Transactional(readOnly = true)
    public List<ConversationDTO> getUserConversations(Long userId) {
        List<Long> ids = memberRepo.findByUserId(userId).stream()
            .map(ConversationMember::getConversationId)
            .toList();
        return conversationRepo.findAllById(ids).stream().map(this::toDTO).toList();
    }

    private void requireUser(Long id) {
        if (id == null || !userRepo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + id + " not found");
        }
    }

    private ConversationDTO toDTO(Conversation c) {
        return new ConversationDTO(c.getId(), c.isGroupChat(), c.getTitle(), c.getCreatedAt());
    }
}
