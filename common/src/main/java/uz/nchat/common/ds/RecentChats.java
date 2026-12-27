package uz.nchat.common.ds;

import java.util.ArrayDeque;
import java.util.Deque;

public class RecentChats {
    public static final int MAX = 10;
    private final Deque<String> chats = new ArrayDeque<>();

    public void open(String chat) {
        chats.remove(chat);
        chats.addFirst(chat);
        if (chats.size() > MAX) {
            chats.removeLast();
        }
    }

    public String mostRecent() {
        return chats.peekFirst();
    }

    public String oldest() {
        return chats.peekLast();
    }

    public String removeOldest() {
        return chats.pollLast();
    }

    public boolean remove(String chat) {
        return chats.remove(chat);
    }

    public int size() {
        return chats.size();
    }
}
