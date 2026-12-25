package uz.nchat.common.model.chat;

import uz.nchat.common.model.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class Chat {

    private final String id;
    private final List<User> participants = new ArrayList<>();

    protected Chat(String id) {
        this.id = Objects.requireNonNull(id, "id");
    }

    public abstract boolean canWrite(User user);

    public abstract String getTitle(User viewer);

    public abstract int getMaxParticipants();

    public boolean addParticipant(User user) {
        if (user == null || isParticipant(user)) {
            return false;
        }
        if (participants.size() >= getMaxParticipants()) {
            throw new IllegalStateException("Chat " + id + " is full (" + getMaxParticipants() + " participants)");
        }
        participants.add(user);
        return true;
    }

    public boolean removeParticipant(User user) {
        return participants.remove(user);
    }

    public boolean isParticipant(User user) {
        return participants.contains(user);
    }

    public List<User> getParticipants() {
        return Collections.unmodifiableList(participants);
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + id + ", participants=" + participants.size() + "}";
    }
}
