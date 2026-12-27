package uz.nchat.common.ds;

import java.util.ArrayDeque;
import java.util.Deque;

public class EditHistory {
    private final Deque<String> versions = new ArrayDeque<>();
    private String current;

    public EditHistory(String originalText) {
        this.current = originalText;
    }
    public void edit(String newText) {
        versions.push(current);
        current = newText;
    }
    public boolean undo() {
        if (versions.isEmpty()) {
            return false;
        }
        current = versions.pop();
        return true;
    }
    public String current() {
        return current;
    }

    public boolean canUndo() {
        return !versions.isEmpty();
    }
    public String peekPrevious() {
        return versions.peek();
    }

    public int size() {
        return versions.size();
    }
}
