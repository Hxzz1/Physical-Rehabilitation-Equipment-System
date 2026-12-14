import java.util.ArrayList;

class BiomedicalTechnician extends User{
    private String technicianLevel;
    private ArrayList<WorkOrder> workOrders = new ArrayList<>();

    BiomedicalTechnician(int userID, String name, String email, String password, String technicianLevel){
        super(userID, name, email, password);
        this.technicianLevel = technicianLevel;
    }

    public void viewWorkOrder(WorkOrder workOrder){

        System.out.println("WorkerID: "+workOrder.getWorkOrderID());

        System.out.println("Issue Description: "+ workOrder.getIssueDescription());

        System.out.println("Status: "+workOrder.getRepairStatus());
       
        System.out.println("Date Issued: "+ workOrder.getDateCreated());
    }

    public void updateWorkOrderStatus(int workOrderID, String newStatus){
        for (WorkOrder w : workOrders){
            if (w.getWorkOrderID() == workOrderID) {
                w.setStatus(newStatus);
                return;
            }
        }
        System.out.println("Work order not found.");
    }

    public void addWorkOrder(WorkOrder workOrder){
        workOrders.add(workOrder);
    }
}