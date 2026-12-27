package uz.nchat.common.ds;

import java.util.LinkedList;

public class PinBanner {
    private final LinkedList<String> pins = new LinkedList<>();

    public void add(String text) {
        pins.addLast(text);
    }

    public String showNext() {
        if (pins.isEmpty()) {
            return null;
        }
        String current = pins.removeFirst();
        pins.addLast(current);
        return current;
    }

    public String peekCurrent() {
        return pins.peekFirst();
    }

    public boolean remove(String text) {
        return pins.remove(text);
    }

    public int size() {
        return pins.size();
    }

    public boolean isEmpty() {
        return pins.isEmpty();
    }
}
