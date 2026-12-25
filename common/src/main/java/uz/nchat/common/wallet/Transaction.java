package uz.nchat.common.wallet;

import uz.nchat.common.model.User;

import java.time.Instant;

public record Transaction(long id, User from, User to, long amount, String note, Instant at) {

    public boolean isBonus() {
        return from == null;
    }

    public String describeFor(User viewer) {
        if (to.equals(viewer)) {
            String source = isBonus() ? "Nchat" : from.toString();
            return "+" + amount + " NC from " + source;
        }
        return "−" + amount + " NC to " + to;
    }
}
