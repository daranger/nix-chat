package uz.nchat.common.ds;

public class ReactionCounter {
    public static final String[] EMOJI = {"👍", "❤️", "😂", "😮", "😢"};

    private final int[] counts = new int[EMOJI.length];  // all zeros at start

    public String mostPopular(){
        int best = 0;
        for (int i = 1; i < counts.length; i++) {
            if (counts[i] > counts[best]) best = i;
        }
        return counts[best] == 0 ? null : EMOJI[best];
    }

    private int indexOf(String emoji) {
        for (int i = 0; i < EMOJI.length; i++) {
            if (EMOJI[i].equals(emoji)) {
                return i;
            }
        }
        return -1; // not found
    }

    // Time complexity: O(r) for the search, then O(1) to increase the counter.
    // Space complexity: O(1).
    public void react(String emoji) {
        int i = indexOf(emoji);
        if (i == -1) {
            throw new IllegalArgumentException("Unknown reaction: " + emoji);
        }
        counts[i]++;
    }
    // Time complexity: O(r). Space complexity: O(1).
    public void unreact(String emoji) {
        int i = indexOf(emoji);
        if (i == -1) {
            throw new IllegalArgumentException("Unknown reaction: " + emoji);
        }
        if (counts[i] > 0) { // never go below zero
            counts[i]--;
        }
    }

    // Time complexity: O(r). Space complexity: O(1).
    public int count(String emoji) {
        int i = indexOf(emoji);
        return i == -1 ? 0 : counts[i];
    }

    // Time complexity: O(r), one pass over the counts. Space complexity: O(1).
    public int total() {
        int sum = 0;
        for (int c : counts) {
            sum += c;
        }
        return sum;
    }


    // Time complexity: O(r). Space complexity: O(1).
    public void reset() {
        for (int i = 0; i < counts.length; i++) {
            counts[i] = 0;
        }
    }

}
