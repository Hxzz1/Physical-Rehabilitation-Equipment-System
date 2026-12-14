import java.time.LocalDate;
import java.util.ArrayList;

public class MaintenanceSystem {
    private String systemTimer;

    public MaintenanceSystem(String systemTimer) {
        this.systemTimer = systemTimer;
    }

    public String getSystemTimer() { return systemTimer; }

    public WorkOrder triggerScheduledMaintenance(Equipment equipment, int workOrderID,
                                                  ArrayList<WorkOrder> workOrders) {
        WorkOrder newOrder = new WorkOrder(
                workOrderID,
                LocalDate.now(),
                "Scheduled maintenance for " + equipment.getEquipmentName(),
                "Pending",
                equipment.getEquipmentID()
        );
        workOrders.add(newOrder);
        equipment.updateStatus("Under Maintenance");
        return newOrder;
    }
}
