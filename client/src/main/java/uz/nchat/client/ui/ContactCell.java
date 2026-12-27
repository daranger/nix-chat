package uz.nchat.client.ui;

import javafx.scene.control.ListCell;
import uz.nchat.client.storage.Contact;

import java.time.Instant;

public class ContactCell extends ListCell<Contact> {
    @Override
    protected void updateItem(Contact contact, boolean empty) {
        super.updateItem(contact, empty);
        if (empty || contact == null) {
            setText(null);
            return;
        }
        setText(contact.user().getDisplayName() + "\n" + contact.lastSeenText(Instant.now()));
    }
}
