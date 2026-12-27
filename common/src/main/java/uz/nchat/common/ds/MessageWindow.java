package uz.nchat.common.ds;

import uz.nchat.common.model.message.Message;

import java.util.ArrayDeque;
import java.util.Deque;

public class MessageWindow {
    public static final int MAX = 50;
    private final Deque<Message> window = new ArrayDeque<>();

    public void addNewest(Message m) {
        window.addLast(m);
        if (window.size() > MAX) {
            window.removeFirst();
        }
    }

    public void loadOlder(Message m) {
        window.addFirst(m);
        if (window.size() > MAX) {
            window.removeLast();
        }
    }

    public Message first() {
        return window.peekFirst();
    }

    public Message last() {
        return window.peekLast();
    }

    public int size() {
        return window.size();
    }

    public boolean isEmpty() {
        return window.isEmpty();
    }
}
