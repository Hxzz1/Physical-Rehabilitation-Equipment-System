class Physiotherapist extends User{
    private String licenseNumber;

    Physiotherapist(int userID, String name, String email, String password, String licenseNumber){
        super(userID, name, email, password);
        this.licenseNumber = licenseNumber;
    }

    public String identifyEquipmentID(Equipment equipment){
        return equipment.getEquipmentID();
    }

    public String reportEquipmentFault(String equipmentID, String faultDetails){
        if ((equipmentID == null || equipmentID.isBlank()) || (faultDetails == null || faultDetails.isBlank())) {
            return "Invalid input, please try again";
        }
        else{
            return "Fault reported\n>>>>>" +equipmentID +": "+faultDetails;
        }
    }
}