package uz.nchat.common.ds;

import uz.nchat.common.model.User;

import java.util.ArrayList;
import java.util.List;

public class GroupMembers {
    public static final int MAX_MEMBERS = 200;

    private final List<User> members = new ArrayList<>();

    // Time complexity: O(n) because of contains(); adding to the end is O(1) amortized.
    // Space complexity: O(1) extra (sometimes ArrayList copies itself into a bigger array, that is O(n)).
    public boolean add(User user) {
        if (members.size() >= MAX_MEMBERS) {
            throw new IllegalStateException("A group can have at most " + MAX_MEMBERS + " members");
        }
        if (members.contains(user)) {
            return false;
        }
        members.add(user);
        return true;
    }

    // Time complexity: O(n). We find the user, then ArrayList shifts the rest to the left.
    // Space complexity: O(1).
    public boolean remove(User user) {
        return members.remove(user);
    }

    // Time complexity: O(n), linear search. Space complexity: O(1).
    public boolean contains(User user) {
        return members.contains(user);
    }

    // Time complexity: O(1), access by index. Space complexity: O(1).
    public User get(int index) {
        return members.get(index);
    }

    // Time complexity: O(1). Space complexity: O(1).
    public int size() {
        return members.size();
    }

    // Time complexity: O(n), one pass. Space complexity: O(k), k = number of matches.
    public List<User> search(String text) {
        List<User> result = new ArrayList<>();
        String query = text.toLowerCase();
        for (User u : members) {
            if (u.getUsername().toLowerCase().contains(query)
                    || u.getDisplayName().toLowerCase().contains(query)) {
                result.add(u);
            }
        }
        return result;
    }

    // Time complexity: O(n), makes a copy. Space complexity: O(n).
    public List<User> getAll() {
        return List.copyOf(members);
    }

    public static void main(String[] args) {
        GroupMembers group = new GroupMembers();
        User roman = new User("roman", "Roman");
        User alisher = new User("alisher", "Alisher");
        User leonard = new User("leonard", "Leonard");

        group.add(roman);
        group.add(alisher);
        group.add(leonard);
        group.add(roman);
        System.out.println("Members: " + group.size());
        System.out.println("Search 'ali': " + group.search("ali"));
        group.remove(leonard);
        System.out.println("After remove: " + group.size());
        System.out.println("First: " + group.get(0));
    }
}
