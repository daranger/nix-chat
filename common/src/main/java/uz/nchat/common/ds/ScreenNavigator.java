package uz.nchat.common.ds;

import java.util.ArrayDeque;
import java.util.Deque;

public class ScreenNavigator {
    private final Deque<String> screens = new ArrayDeque<>();

    public void open(String screen) {
        screens.push(screen);
    }

    public String back() {
        if (screens.size() <= 1) {
            return current();
        }
        screens.pop();
        return current();
    }
    public String current() {
        return screens.peek();
    }

    public boolean canGoBack() {
        return screens.size() > 1;
    }

    public int depth() {
        return screens.size();
    }

    public void reset() {
        screens.clear();
    }
}
