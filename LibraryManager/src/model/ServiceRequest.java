package model;

/**
 * طلب خدمة يُسند للموظف الحالي بالدوران.
 * المالك: Amir (L) — المهمة L2.
 */
public class ServiceRequest {
    private final String requestId;
    private final String description;
    private String assignedTo;

    public ServiceRequest(String requestId, String description) {
        this.requestId = requestId;
        this.description = description;
    }

    public String getRequestId() { return requestId; }
    public String getDescription() { return description; }
    public String getAssignedTo() { return assignedTo; }

    public void setAssignedTo(String employeeId) {
        this.assignedTo = employeeId;
    }

    @Override
    public String toString() {
        return requestId + " | " + description + " | assignedTo=" + assignedTo;
    }
}
