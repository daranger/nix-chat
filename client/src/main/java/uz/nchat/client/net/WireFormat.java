package uz.nchat.client.net;

import uz.nchat.common.model.User;
import uz.nchat.common.model.message.Message;
import uz.nchat.common.model.message.SystemMessage;
import uz.nchat.common.model.message.TextMessage;

public final class WireFormat {

    private static final String SEPARATOR = ": ";

    private WireFormat() {
    }

    public static Message decode(String raw, String chatId) {
        int separator = raw.indexOf(SEPARATOR);
        if (separator > 0) {
            String username = raw.substring(0, separator);
            String text = raw.substring(separator + SEPARATOR.length());
            if (User.isValidUsername(username) && !text.isBlank()) {
                return new TextMessage(chatId, new User(username), text);
            }
        }
        return new SystemMessage(chatId, raw);
    }
}
