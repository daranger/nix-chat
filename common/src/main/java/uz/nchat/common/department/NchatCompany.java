package uz.nchat.common.department;

import java.util.List;

public final class NchatCompany {

    private static final List<Department> DEPARTMENTS = List.of(
            new MessagingDepartment(),
            new WalletDepartment(),
            new MusicDepartment(),
            new GamesDepartment(),
            new StoreDepartment(),
            new SecurityDepartment());

    private NchatCompany() {
    }

    public static List<Department> getDepartments() {
        return DEPARTMENTS;
    }

    public static Department find(String name) {
        for (Department department : DEPARTMENTS) {
            if (department.getName().equalsIgnoreCase(name)) {
                return department;
            }
        }
        return null;
    }

    public static int totalPositions() {
        int total = 0;
        for (Department department : DEPARTMENTS) {
            total += department.getPositions().size();
        }
        return total;
    }
}
