package uz.nchat.common.ds;

import uz.nchat.common.model.message.Message;

import java.util.LinkedList;

public class ReplyChain {
    private final LinkedList<Message> replies = new LinkedList<>();
    public void addReply(Message m) {
        replies.addLast(m);
    }

    public Message firstReply() {
        return replies.peekFirst();
    }

    public Message replyAt(int index) {
        return replies.get(index);
    }

    public boolean contains(Message m) {
        return replies.contains(m);
    }

    public int size() {
        return replies.size();
    }

    public void printThread() {
        for (Message m : replies) {
            System.out.println(m.preview());
        }
    }
}
