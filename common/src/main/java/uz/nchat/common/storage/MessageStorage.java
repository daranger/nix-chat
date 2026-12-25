package uz.nchat.common.storage;

import uz.nchat.common.model.message.Message;

import java.util.List;

public interface MessageStorage {

    void save(Message message);

    List<Message> findByChat(String chatId);

    default List<Message> findLast(String chatId, int limit) {
        List<Message> all = findByChat(chatId);
        int from = Math.max(0, all.size() - limit);
        return all.subList(from, all.size());
    }

    int count();
}
