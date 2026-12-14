import java.time.LocalDate;

public class WorkOrder {
    private int workOrderID;
    private LocalDate dateCreated;
    private String issueDescription;
    private String repairStatus;
    private String equipmentID;

    public WorkOrder(int workOrderID, LocalDate dateCreated,
                     String issueDescription, String repairStatus, String equipmentID) {
        this.workOrderID = workOrderID;
        this.dateCreated = dateCreated;
        this.issueDescription = issueDescription;
        this.repairStatus = repairStatus;
        this.equipmentID = equipmentID;
    }

    public int getWorkOrderID() { return workOrderID; }
    public LocalDate getDateCreated() { return dateCreated; }
    public String getIssueDescription() { return issueDescription; }
    public String getRepairStatus() { return repairStatus; }
    public String getEquipmentID() { return equipmentID; }

    public void setStatus(String newStatus) {
        repairStatus = newStatus;
    }

    public void displayWorkOrder() {
        System.out.printf("%-8d %-12s %-12s %-18s %s%n",
                workOrderID, dateCreated, equipmentID, repairStatus, issueDescription);
    }
}
