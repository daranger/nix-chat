package uz.nchat.common.ds;

public class MyMediaGallery {
    private static class Node {
        String photo;
        Node prev;
        Node next;

        Node(String photo) {
            this.photo = photo;
        }
    }

    private Node head;
    private Node tail;
    private Node current;

    public void addPhoto(String photo) {
        Node node = new Node(photo);
        if (head == null) {
            head = node;
            current = node;
        } else {
            tail.next = node;
            node.prev = tail;
        }
        tail = node;
    }

    public String next() {
        if (current == null || current.next == null) {
            return null;
        }
        current = current.next;
        return current.photo;
    }

    public String previous() {
        if (current == null || current.prev == null) {
            return null;
        }
        current = current.prev;
        return current.photo;
    }

    public String current() {
        return current == null ? null : current.photo;
    }
}
