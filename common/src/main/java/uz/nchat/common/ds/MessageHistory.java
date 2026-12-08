package uz.nchat.common.ds;

import uz.nchat.common.model.message.Message;

import java.util.Arrays;

/**
 * Message history of a chat, written as our own dynamic array (no ArrayList).
 * Why a dynamic array: a chat keeps getting new messages, so the size is unknown.
 * When the array is full we create a new one twice as big and copy everything (resize).
 */
public class MessageHistory {

    private static final int INITIAL_CAPACITY = 4;

    private Message[] data = new Message[INITIAL_CAPACITY]; // not final: we replace it when it grows
    private int size = 0;                                    // how many cells are used

    // Time complexity: O(1) amortized. Usually we just write to data[size].
    // Only when the array is full, resize() copies n elements: O(n). Because the size doubles,
    // this happens rarely, so on average each add is O(1).
    // Space complexity: O(1) usually, O(n) during resize.
    public void add(Message m) {
        if (size == data.length) {
            resize();
        }
        data[size++] = m;
    }

    // Time complexity: O(n), copies all n elements. Space complexity: O(n), the new array.
    private void resize() {
        Message[] bigger = new Message[data.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[i];
        }
        data = bigger;
    }

    // Time complexity: O(1), access by index. Space complexity: O(1).
    public Message get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
        }
        return data[index];
    }

    // Time complexity: O(1). Space complexity: O(1).
    public Message removeLast() {
        if (size == 0) {
            throw new IllegalStateException("History is empty");
        }
        Message last = data[--size];
        data[size] = null; // free the cell
        return last;
    }

    // Time complexity: O(1). Space complexity: O(1).
    public int size() {
        return size;
    }

    // Time complexity: O(1). Space complexity: O(1).
    public int capacity() {
        return data.length;
    }

    // Time complexity: O(1). Space complexity: O(1).
    public boolean isEmpty() {
        return size == 0;
    }

    // Time complexity: O(k), copies the last k messages. Space complexity: O(k).
    public Message[] last(int k) {
        int from = Math.max(0, size - k);
        return Arrays.copyOfRange(data, from, size);
    }

    public static void main(String[] args) {
        uz.nchat.common.model.User roman = new uz.nchat.common.model.User("roman", "Roman");
        MessageHistory history = new MessageHistory();
        System.out.println("Capacity at start: " + history.capacity()); // 4

        for (int i = 1; i <= 5; i++) {
            history.add(new uz.nchat.common.model.message.TextMessage("general", roman, "Message " + i));
        }
        System.out.println("Size: " + history.size());               // 5
        System.out.println("Capacity after grow: " + history.capacity()); // 8
        System.out.println("Third: " + history.get(2).preview());    // Message 3
        System.out.println("Removed: " + history.removeLast().preview()); // Message 5
        System.out.println("Last 2: " + history.last(2).length);     // 2
    }
}
