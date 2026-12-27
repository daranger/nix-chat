package uz.nchat.common.ds;

public class MyPinBanner {
    private static class Node {
        String pin;
        Node next;

        Node(String pin) {
            this.pin = pin;
        }
    }

    private Node current;
    private Node tail;

    public void add(String pin) {
        Node node = new Node(pin);
        if (tail == null) {
            node.next = node;
            current = node;
        } else {
            node.next = tail.next;
            tail.next = node;
        }
        tail = node;
    }

    public String showNext() {
        if (current == null) {
            return null;
        }
        String pin = current.pin;
        current = current.next;
        return pin;
    }
}
