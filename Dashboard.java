import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Dashboard {
    private String dashboardURL;
    private static final Scanner input = new Scanner(System.in);

    private static final ArrayList<Equipment> equipmentList = new ArrayList<>();
    private static final ArrayList<WorkOrder> workOrderList = new ArrayList<>();
    private static final ArrayList<complianceReport> reportList = new ArrayList<>();
    private static final ArrayList<VendorContract> contractList = new ArrayList<>();

    private static int nextWorkOrderID = 1001;

    public Dashboard(String dashboardURL) {
        this.dashboardURL = dashboardURL;
    }

    public void displayEquipmentList() {
        System.out.println("\\n================ EQUIPMENT LIST ================");
        if (equipmentList.isEmpty()) {
            System.out.println("No equipment records found.");
            return;
        }
        System.out.printf("%-12s %-24s %-18s %-15s%n",
                "Equipment ID", "Equipment Name", "Status", "Last Maintenance");
        for (Equipment equipment : equipmentList) {
            equipment.displayEquipment();
        }
    }

    private static Equipment findEquipment(String id) {
        for (Equipment equipment : equipmentList) {
            if (equipment.getEquipmentID().equalsIgnoreCase(id)) {
                return equipment;
            }
        }
        return null;
    }

    private static WorkOrder findWorkOrder(int id) {
        for (WorkOrder order : workOrderList) {
            if (order.getWorkOrderID() == id) {
                return order;
            }
        }
        return null;
    }

    private static void addEquipment() {
        System.out.print("Enter equipment ID: ");
        String id = input.nextLine();
        if (findEquipment(id) != null) {
            System.out.println("Equipment ID already exists.");
            return;
        }
        System.out.print("Enter equipment name: ");
        String name = input.nextLine();
        System.out.print("Enter operational status (Operational/Under Maintenance): ");
        String status = input.nextLine();
        equipmentList.add(new Equipment(id, name, status, LocalDate.now()));
        System.out.println("Equipment added successfully.");
    }

    private static void updateEquipmentStatus() {
        System.out.print("Enter equipment ID: ");
        Equipment equipment = findEquipment(input.nextLine());
        if (equipment == null) {
            System.out.println("Equipment not found.");
            return;
        }
        System.out.print("Enter new status: ");
        equipment.updateStatus(input.nextLine());
        System.out.println("Equipment status updated.");
    }

    private static void createWorkOrder() {
        System.out.print("Enter equipment ID: ");
        String equipmentID = input.nextLine();
        Equipment equipment = findEquipment(equipmentID);
        if (equipment == null) {
            System.out.println("Equipment not found. Add the equipment first.");
            return;
        }
        System.out.print("Describe the issue: ");
        String issue = input.nextLine();
        WorkOrder order = new WorkOrder(nextWorkOrderID++, LocalDate.now(),
                issue, "Pending", equipmentID);
        workOrderList.add(order);
        System.out.println("Work order created. Work Order ID: " + order.getWorkOrderID());
    }

    private static void displayWorkOrders() {
        System.out.println("\\n================ WORK ORDER LIST ================");
        if (workOrderList.isEmpty()) {
            System.out.println("No work orders found.");
            return;
        }
        System.out.printf("%-8s %-12s %-12s %-18s %s%n",
                "Order ID", "Date", "Equipment", "Repair Status", "Issue");
        for (WorkOrder order : workOrderList) {
            order.displayWorkOrder();
        }
    }

    private static void updateWorkOrder() {
        System.out.print("Enter work order ID: ");
        try {
            int id = Integer.parseInt(input.nextLine());
            WorkOrder order = findWorkOrder(id);
            if (order == null) {
                System.out.println("Work order not found.");
                return;
            }
            System.out.print("Enter new status (Pending/In Progress/Completed): ");
            String status = input.nextLine();
            BiomedicalTechnician technician = new BiomedicalTechnician(
                    2, "System Technician", "technician@hospital.com",
                    "1234", "Senior");
            technician.updateWorkOrderStatus(order.getWorkOrderID(), status);

            if (status.equalsIgnoreCase("Completed")) {
                Equipment equipment = findEquipment(order.getEquipmentID());
                if (equipment != null) {
                    equipment.updateStatus("Operational");
                    equipment.updateMaintenanceDate(LocalDate.now());
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric work order ID.");
        }
    }

    private static void reportEquipmentFault() {
        System.out.print("Enter equipment ID: ");
        Equipment equipment = findEquipment(input.nextLine());
        if (equipment == null) {
            System.out.println("Equipment not found.");
            return;
        }
        System.out.print("Enter fault details: ");
        String details = input.nextLine();
        Physiotherapist physiotherapist = new Physiotherapist(
                3, "System Physiotherapist", "physio@hospital.com",
                "1234", "PHY-001");
        physiotherapist.reportEquipmentFault(equipment.getEquipmentID(), details);
        WorkOrder order = new WorkOrder(nextWorkOrderID++, LocalDate.now(),
                details, "Pending", equipment.getEquipmentID());
        workOrderList.add(order);
        System.out.println("A work order has been created. ID: " + order.getWorkOrderID());
    }

    private static void scheduledMaintenance() {
        System.out.print("Enter equipment ID: ");
        Equipment equipment = findEquipment(input.nextLine());
        if (equipment == null) {
            System.out.println("Equipment not found.");
            return;
        }
        MaintenanceSystem system = new MaintenanceSystem("Daily");
        WorkOrder order = system.triggerScheduledMaintenance(
                equipment, nextWorkOrderID++, workOrderList);
        System.out.println("Scheduled maintenance work order created. ID: "
                + order.getWorkOrderID());
    }

    private static void complianceAndContracts() {
        FacilityManager manager = new FacilityManager(
                4, "Facility Manager", "manager@hospital.com",
                "1234", "FM-01");

        System.out.println("\\n1. Generate compliance report");
        System.out.println("2. View compliance reports");
        System.out.println("3. Add vendor contract");
        System.out.println("4. View vendor contracts");
        System.out.println("5. Update vendor contract");
        System.out.print("Choose: ");

        switch (input.nextLine()) {
            case "1":
                System.out.print("Enter report ID: ");
                String reportID = input.nextLine();
                complianceReport report = manager.generateComplianceReport(reportID, workOrderList);
                reportList.add(report);
                report.exportReport();
                break;
            case "2":
                manager.displayReports(reportList);
                break;
            case "3":
                System.out.print("Enter contract ID: ");
                String contractID = input.nextLine();
                System.out.print("Enter vendor name: ");
                String vendor = input.nextLine();
                System.out.print("Enter expiry date (YYYY-MM-DD): ");
                try {
                    LocalDate expiry = LocalDate.parse(input.nextLine());
                    contractList.add(new VendorContract(contractID, vendor, expiry));
                    System.out.println("Vendor contract added.");
                } catch (Exception e) {
                    System.out.println("Invalid date. Use YYYY-MM-DD.");
                }
                break;
            case "4":
                if (contractList.isEmpty()) {
                    System.out.println("No vendor contracts found.");
                } else {
                    System.out.printf("%-12s %-25s %-15s%n",
                            "Contract ID", "Vendor Name", "Expiry Date");
                    for (VendorContract contract : contractList) {
                        contract.displayContract();
                    }
                }
                break;
            case "5":
                System.out.print("Enter contract ID: ");
                String searchID = input.nextLine();
                VendorContract selected = null;
                for (VendorContract contract : contractList) {
                    if (contract.getContractID().equalsIgnoreCase(searchID)) {
                        selected = contract;
                        break;
                    }
                }
                if (selected == null) {
                    System.out.println("Contract not found.");
                    break;
                }
                System.out.print("Enter updated vendor name: ");
                String newVendor = input.nextLine();
                System.out.print("Enter new expiry date (YYYY-MM-DD): ");
                try {
                    LocalDate newExpiry = LocalDate.parse(input.nextLine());
                    manager.manageVendorContract(contractList, "UPDATE",
                            selected.getContractID(), newVendor, newExpiry);
                } catch (Exception e) {
                    System.out.println("Invalid date. Use YYYY-MM-DD.");
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private static void showMenu() {
        System.out.println("\\n==============================================");
        System.out.println(" PHYSICAL REHABILITATION EQUIPMENT SYSTEM");
        System.out.println("==============================================");
        System.out.println("1. Add equipment");
        System.out.println("2. Display equipment");
        System.out.println("3. Update equipment status");
        System.out.println("4. Report equipment fault");
        System.out.println("5. Create work order");
        System.out.println("6. Display work orders");
        System.out.println("7. Update work order status");
        System.out.println("8. Trigger scheduled maintenance");
        System.out.println("9. Compliance report and vendor contract");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    public static void main(String[] args) {
        Dashboard dashboard = new Dashboard("localhost/rehabilitation-dashboard");
        boolean running = true;

        while (running) {
            showMenu();
            String choice = input.nextLine();

            switch (choice) {
                case "1": addEquipment(); break;
                case "2": dashboard.displayEquipmentList(); break;
                case "3": updateEquipmentStatus(); break;
                case "4": reportEquipmentFault(); break;
                case "5": createWorkOrder(); break;
                case "6": displayWorkOrders(); break;
                case "7": updateWorkOrder(); break;
                case "8": scheduledMaintenance(); break;
                case "9": complianceAndContracts(); break;
                case "0":
                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        input.close();
    }
}
