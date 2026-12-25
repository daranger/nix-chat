package uz.nchat.common.model.message;

import uz.nchat.common.model.User;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

public abstract class Message {

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm").withZone(ZoneId.systemDefault());

    private final String id;
    private final String chatId;
    private final User sender;
    private final Instant sentAt;

    protected Message(String id, String chatId, User sender, Instant sentAt) {
        this.id = (id == null) ? UUID.randomUUID().toString() : id;
        this.chatId = Objects.requireNonNull(chatId, "chatId");
        this.sender = sender;
        this.sentAt = (sentAt == null) ? Instant.now() : sentAt;
    }

    public abstract String preview();

    public abstract String getType();

    public String format() {
        String author = (sender == null) ? "Nchat" : sender.getUsername();
        return "[" + formattedTime() + "] " + author + ": " + preview();
    }

    public String formattedTime() {
        return TIME_FORMAT.format(sentAt);
    }

    public boolean isFrom(User user) {
        return sender != null && sender.equals(user);
    }

    public String getId() {
        return id;
    }

    public String getChatId() {
        return chatId;
    }

    public User getSender() {
        return sender;
    }

    public Instant getSentAt() {
        return sentAt;
    }

    @Override
    public String toString() {
        return getType() + "{" + format() + "}";
    }
}
