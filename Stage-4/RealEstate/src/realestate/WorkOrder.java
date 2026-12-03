package realestate;

import java.util.Date;

public class WorkOrder {
    private String orderId;
    private String unitId;
    private String description;
    private String status; // e.g., PENDING, IN_PROGRESS, COMPLETED
    private Date dateCreated;

    public WorkOrder(String orderId, String unitId, String description) {
        this.orderId = orderId;
        this.unitId = unitId;
        this.description = description;
        this.status = "PENDING";
        this.dateCreated = new Date();
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    /**
     * Restores the status and creation date of a work order that was saved earlier.
     */
    public void restoreState(String status, Date dateCreated) {
        this.status = status;
        this.dateCreated = dateCreated;
    }

    // Getters and Setters
    public String getOrderId() { return orderId; }
    public String getUnitId() { return unitId; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public Date getDateCreated() { return dateCreated; }
}
