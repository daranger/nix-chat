package uz.nchat.common.model;

public enum Role {
    OWNER(3),
    ADMIN(2),
    MEMBER(1);

    private final int level;

    Role(int level) {
        this.level = level;
    }

    public boolean canManage(Role other) {
        return this != MEMBER && this.level > other.level;
    }

    public boolean canPost() {
        return true;
    }
}
