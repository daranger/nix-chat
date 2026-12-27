package uz.nchat.common.ds;

import uz.nchat.common.model.message.Message;

public class MyReplyChain {
    private static class Node {
        Message value;
        Node next;

        Node(Message value) {
            this.value = value;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void addReply(Message m) {
        Node node = new Node(m);
        if (head == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    public boolean contains(Message m) {
        Node cur = head;
        while (cur != null) {
            if (cur.value.equals(m)) {
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    public void printThread() {
        Node cur = head;
        while (cur != null) {
            System.out.println(cur.value.preview());
            cur = cur.next;
        }
    }

    public int size() {
        return size;
    }
}
