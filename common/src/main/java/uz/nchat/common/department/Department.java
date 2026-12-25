package uz.nchat.common.department;

import uz.nchat.common.model.User;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class Department {

    private final Map<User, Position> staff = new LinkedHashMap<>();

    public abstract String getName();

    public abstract String getMission();

    public abstract List<Position> getPositions();

    public abstract String getCodePackage();

    public void assign(User user, String positionTitle) {
        Position position = findPosition(positionTitle);
        if (position == null) {
            throw new IllegalArgumentException(getName() + " has no position '" + positionTitle + "'");
        }
        staff.put(user, position);
    }

    public Position findPosition(String title) {
        for (Position position : getPositions()) {
            if (position.title().equalsIgnoreCase(title)) {
                return position;
            }
        }
        return null;
    }

    public Position getPositionOf(User user) {
        return staff.get(user);
    }

    public Map<User, Position> getStaff() {
        return Collections.unmodifiableMap(staff);
    }

    public String describe() {
        StringBuilder text = new StringBuilder(getName() + " Department — " + getMission());
        int number = 1;
        for (Position position : getPositions()) {
            text.append("\n  ").append(number++).append(". ").append(position.title());
        }
        return text.toString();
    }

    @Override
    public String toString() {
        return getName() + " (" + getPositions().size() + " positions, " + staff.size() + " staff)";
    }
}
