import java.time.LocalDate;

class Equipment{
    private String equipmentID, equipmentName, operationalStatus;
    private LocalDate lastMaintenanceDate;

    Equipment(String equipmentID, String equipmentName,
          String operationalStatus, LocalDate lastMaintenanceDate) {
    this.equipmentID = equipmentID;
    this.equipmentName = equipmentName;
    this.operationalStatus = operationalStatus;
    this.lastMaintenanceDate = lastMaintenanceDate;
}

    public String getEquipmentID() {
        return equipmentID;
    }
    public String getEquipmentName(){
        return equipmentName;
    }
    public String getOperationalStatus(){
        return operationalStatus;
    }
    public LocalDate getMaintenanceDate(){
        return lastMaintenanceDate;
    }

    public void updateStatus(String newStatus){
        if (newStatus == null || newStatus.isEmpty()) {
            System.out.println("Invalid status! Please enter again.");
        }
        else{
            this.operationalStatus = newStatus;
        }
    }

    public void updateMaintenanceDate(LocalDate newDate) {
    this.lastMaintenanceDate = newDate;
}

public void displayEquipment() {
    System.out.printf("%-12s %-24s %-18s %-15s%n",
            equipmentID, equipmentName, operationalStatus, lastMaintenanceDate);
}
}