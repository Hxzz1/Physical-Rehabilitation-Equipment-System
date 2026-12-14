import java.time.LocalDate;
import java.util.List;

public class FacilityManager extends User {
    private String officeNumber;

    public FacilityManager(int userID, String name, String email, String password, String officeNumber) {
        super(userID, name, email, password);
        this.officeNumber = officeNumber;
    }

    public String getOfficeNumber() {
        return officeNumber;
    }

    public void setOfficeNumber(String officeNumber) {
        this.officeNumber = officeNumber;
    }

    public complianceReport generateComplianceReport(String reportID, List<WorkOrder> workOrders) {
        int safetyScore = 100;

        for (WorkOrder wo : workOrders) {
            if (!wo.getRepairStatus().equalsIgnoreCase("Completed")) {
                safetyScore -= 10;
            }
        }

        if (safetyScore < 0) {
            safetyScore = 0;
        }

        return new complianceReport(reportID, LocalDate.now(), safetyScore);
    }

    public void displayReports(List<complianceReport> reports) {
        System.out.println("\n================ COMPLIANCE REPORT LIST ================");
        if (reports.isEmpty()) {
            System.out.println("No compliance reports found.");
            return;
        }

        System.out.printf("%-12s %-14s %-12s %s%n",
                "Report ID", "Generation Date", "Safety Score", "Status");
        for (complianceReport report : reports) {
            report.displayReportRow();
        }
    }

    public void manageVendorContract(List<VendorContract> contracts, String action,
            String contractID, String vendorName, LocalDate expirationDate) {
        if (action.equalsIgnoreCase("ADD")) {
            contracts.add(new VendorContract(contractID, vendorName, expirationDate));
            System.out.println("Vendor contract " + contractID + " added.");
        } else if (action.equalsIgnoreCase("UPDATE")) {
            for (VendorContract vc : contracts) {
                if (vc.getContractID().equalsIgnoreCase(contractID)) {
                    vc.updateContractDetails(vendorName, expirationDate);
                    System.out.println("Vendor contract " + contractID + " updated.");
                    return;
                }
            }
            System.out.println("Contract ID " + contractID + " not found.");
        } else if (action.equalsIgnoreCase("DELETE")) {
            for (int i = 0; i < contracts.size(); i++) {
                if (contracts.get(i).getContractID().equalsIgnoreCase(contractID)) {
                    contracts.remove(i);
                    System.out.println("Vendor contract " + contractID + " deleted.");
                    return;
                }
            }
            System.out.println("Contract ID " + contractID + " not found.");
        }
    }

    public void displayFacilityManager() {
        System.out.printf("%-8d %-20s %-26s %s%n",
                getUserID(), getName(), getEmail(), officeNumber);
    }
}