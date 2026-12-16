package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.util.Util;

@EqualsAndHashCode
@ToString
@Getter
public class Department {
    private String departmentId;
    @Setter private String departmentName;

    private static int nextId = 0;

    public void updateDepartmentId() {
        this.departmentId = String.format("D%02d", nextId++);
    }

    /**
     * check if the department name is valid or not
     * @param departmentName the department name being checked
     * @return a boolean if the department name is valid or not
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName.length() <= 0) {
            return false;
        }
        for (int i = 0; i < departmentName.length(); i++) {
            if (!Character.isLetter(departmentName.charAt(i)) && departmentName.charAt(i) != ' ') {
                return false;
            }
        }
        return true;
    }

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
            updateDepartmentId();
        }
    }
}
