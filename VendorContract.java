import java.time.LocalDate;

public class VendorContract {
    private String contractID;
    private String vendorName;
    private LocalDate expirationDate;

    public VendorContract(String contractID, String vendorName, LocalDate expirationDate) {
        this.contractID = contractID;
        this.vendorName = vendorName;
        this.expirationDate = expirationDate;
    }

    public String getContractID() { return contractID; }
    public String getVendorName() { return vendorName; }
    public LocalDate getExpirationDate() { return expirationDate; }

    public void updateContractDetails(String newVendorName, LocalDate newExpirationDate) {
        vendorName = newVendorName;
        expirationDate = newExpirationDate;
    }

    public void displayContract() {
        System.out.printf("%-12s %-25s %-15s%n",
                contractID, vendorName, expirationDate);
    }
}
