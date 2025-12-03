import java.io.*;
import java.util.*;

public class PayrollService {

    private List<Employee> employees;
    private static final String FILE_NAME = "employees.txt";

    public PayrollService() {
        employees = loadEmployees();
    }

    private List<Employee> loadEmployees() {
        List<Employee> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String dept = data[2];
                String desig = data[3];
                double basic = Double.parseDouble(data[4]);
                double allow = Double.parseDouble(data[5]);
                double ded = Double.parseDouble(data[6]);

                list.add(new Employee(id, name, dept, desig, basic, allow, ded));
            }
        } catch (FileNotFoundException e) {
            // ignore
        } catch (Exception e) {
            System.out.println("Error loading employees: " + e.getMessage());
        }

        return list;
    }

    private void saveEmployees() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee e : employees) {
                bw.write(e.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving employees: " + e.getMessage());
        }
    }

    public int generateEmployeeId() {
        if (employees.isEmpty())
            return 101;
        return employees.get(employees.size() - 1).getId() + 1;
    }

    public void addEmployee(Employee e) {
        employees.add(e);
        saveEmployees();
        System.out.println("Employee added!");
    }

    public void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        employees.forEach(System.out::println);
    }

    public void searchEmployee(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                System.out.println(e);
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    public void deleteEmployee(int id) {
        boolean removed = employees.removeIf(e -> e.getId() == id);
        if (removed) {
            saveEmployees();
            System.out.println("Employee deleted.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void updateEmployee(int id, String newName, String newDept, String newDesig) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setName(newName);
                e.setDepartment(newDept);
                e.setDesignation(newDesig);
                saveEmployees();
                System.out.println("Employee updated!");
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    public void calculateSalarySlip(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.recalculatePayroll();
                saveEmployees();
                System.out.println("\n--- Salary Slip ---");
                System.out.println("ID: " + e.getId());
                System.out.println("Name: " + e.getName());
                System.out.println("Department: " + e.getDepartment());
                System.out.println("Designation: " + e.getDesignation());
                System.out.println("Basic Salary: " + e.getBasicSalary());
                System.out.println("Allowances: " + e.getAllowances());
                System.out.println("Deductions: " + e.getDeductions());
                System.out.println("Net Pay: " + e.getNetPay());
                return;
            }
        }
        System.out.println("Employee not found.");
    }
}
