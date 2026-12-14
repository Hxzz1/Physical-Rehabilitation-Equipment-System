import java.time.LocalDate;

public class complianceReport {
    private String reportID;
    private LocalDate generationDate;
    private int safetyScore;

    public complianceReport(String reportID, LocalDate generationDate, int safetyScore) {
        this.reportID = reportID;
        this.generationDate = generationDate;
        this.safetyScore = safetyScore;
    }

    public String getReportID() {
        return reportID;
    }

    public LocalDate getGenerationDate() {
        return generationDate;
    }

    public int getSafetyScore() {
        return safetyScore;
    }

    public void setSafetyScore(int safetyScore) {
        this.safetyScore = safetyScore;
    }

    public String getComplianceStatus() {
        if (safetyScore >= 85) {
            return "Compliant";
        } else if (safetyScore >= 65) {
            return "Partially Compliant";
        } else {
            return "Non-Compliant";
        }
    }

    public void exportReport() {
        System.out.println("==========================================================");
        System.out.println("              FACILITY COMPLIANCE REPORT");
        System.out.println("==========================================================");
        System.out.printf("%-18s : %s%n", "Report ID", reportID);
        System.out.printf("%-18s : %s%n", "Generation Date", generationDate);
        System.out.printf("%-18s : %d / 100%n", "Safety Score", safetyScore);
        System.out.printf("%-18s : %s%n", "Status", getComplianceStatus());
        System.out.println("==========================================================");
    }

    public void displayReportRow() {
        System.out.printf("%-12s %-14s %-12d %s%n",
                reportID, generationDate, safetyScore, getComplianceStatus());
    }
}