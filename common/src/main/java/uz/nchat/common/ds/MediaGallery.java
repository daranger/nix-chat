package uz.nchat.common.ds;

import java.util.LinkedList;
import java.util.ListIterator;

public class MediaGallery {
    private final LinkedList<String> photos = new LinkedList<>();
    private ListIterator<String> cursor;

    public void addPhoto(String photo) {
        photos.addLast(photo);
        cursor = photos.listIterator();
    }

    public String next() {
        return cursor.hasNext() ? cursor.next() : null;
    }

    public String previous() {
        return cursor.hasPrevious() ? cursor.previous() : null;
    }

    public boolean hasNext() {
        return cursor.hasNext();
    }

    public boolean hasPrevious() {
        return cursor.hasPrevious();
    }

    public int count() {
        return photos.size();
    }
}
