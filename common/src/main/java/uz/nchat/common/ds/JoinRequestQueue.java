package uz.nchat.common.ds;

import uz.nchat.common.model.User;

import java.util.ArrayDeque;
import java.util.Queue;

public class JoinRequestQueue {
    private final Queue<User> requests = new ArrayDeque<>();

    public void request(User user) {
        if (!requests.contains(user)) {
            requests.offer(user);
        }
    }

    public User approveNext() {
        return requests.poll();
    }

    public User rejectNext() {
        return requests.poll();
    }

    public User peek() {
        return requests.peek();
    }

    public int pendingCount() {
        return requests.size();
    }

    public boolean hasRequests() {
        return !requests.isEmpty();
    }
}
