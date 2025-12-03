import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        PayrollService service = new PayrollService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== Employee Payroll Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Generate Salary Slip");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    int id = service.generateEmployeeId();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String desig = sc.nextLine();

                    System.out.print("Enter Basic Salary: ");
                    double basic = sc.nextDouble();

                    System.out.print("Enter Allowances: ");
                    double allow = sc.nextDouble();

                    System.out.print("Enter Deductions: ");
                    double ded = sc.nextDouble();

                    service.addEmployee(new Employee(id, name, dept, desig, basic, allow, ded));
                    break;

                case 2:
                    service.viewAllEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int sid = sc.nextInt();
                    service.searchEmployee(sid);
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String nname = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String ndept = sc.nextLine();

                    System.out.print("Enter New Designation: ");
                    String ndesig = sc.nextLine();

                    service.updateEmployee(uid, nname, ndept, ndesig);
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");
                    int did = sc.nextInt();
                    service.deleteEmployee(did);
                    break;

                case 6:
                    System.out.print("Enter Employee ID: ");
                    int ssid = sc.nextInt();
                    service.calculateSalarySlip(ssid);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
