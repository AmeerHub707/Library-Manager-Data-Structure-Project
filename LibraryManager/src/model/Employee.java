package model;

/**
 * نموذج الموظف (يُستخدم في الدوران Circular).
 * المالك: Amir (L) — المهمة L2.
 */
public class Employee {
    private final String employeeId;
    private final String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return employeeId + " - " + name;
    }
}
