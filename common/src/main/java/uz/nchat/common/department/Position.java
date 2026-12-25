package uz.nchat.common.department;

public record Position(String title, String responsibility) {

    public Position {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Position title is required");
        }
        responsibility = (responsibility == null) ? "" : responsibility;
    }
}
