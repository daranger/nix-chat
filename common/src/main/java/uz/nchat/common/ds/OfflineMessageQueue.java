package uz.nchat.common.ds;

import uz.nchat.common.model.message.Message;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class OfflineMessageQueue {
    private final Queue<Message> pending = new ArrayDeque<>();
    public void enqueue(Message m) {
        pending.offer(m);
    }

    public Message deliverNext() {
        return pending.poll();
    }

    public Message peek() {
        return pending.peek();
    }

    public boolean isEmpty() {
        return pending.isEmpty();
    }

    public int size() {
        return pending.size();
    }

    public List<Message> deliverAll() {
        List<Message> delivered = new ArrayList<>();
        while (!pending.isEmpty()) {
            delivered.add(pending.poll());
        }
        return delivered;
    }
}
