package uz.nchat.common.ds;


import uz.nchat.common.model.message.Message;

public class PinnedMessages {
    public static final int MAX_PINS = 5;
    private final Message[] pins = new Message[MAX_PINS];
    private int count = 0;

    public boolean isFull(){
        return count == MAX_PINS;
    }

    public boolean contains(Message m){
        for (int i =0; i<count; i++){
            if(pins[i].equals(m)){
                return true;
            }
        }
        return false;
    }
    public void pin(Message m){
        if(isFull()){
            throw new IllegalStateException("You can pin at most "+MAX_PINS+" messages");
        }
        if(contains(m)){
            return;
        }
        /*
        This class keeps pinned messages in memory to show how a static array works.
         In the real app, the server would also save each pin to the database,
          and this array would work like a fast cache with the 5-message limit.
         */
        pins[count++] = m;
    }

    public boolean unpin(Message m) {
        int index = -1;
        for (int i = 0; i < count; i++) {
            if (pins[i].equals(m)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return false;
        }
        for (int j = index; j < count - 1; j++) {
            pins[j] = pins[j + 1];
        }
        pins[--count] = null;   // сначала count стал 3, потом pins[3] = null
        return true;
    }
    public Message[] getAll() {
        return java.util.Arrays.copyOf(pins, count);
    }
    public int size() {
        return count;
    }
}
