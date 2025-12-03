public class Employee {
    private int id;
    private String name;
    private String department;
    private String designation;
    private double basicSalary;
    private double allowances;
    private double deductions;
    private double netPay;

    public Employee(int id, String name, String department, String designation, double basicSalary, double allowances,
            double deductions) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.basicSalary = basicSalary;
        this.allowances = allowances;
        this.deductions = deductions;
        this.netPay = (basicSalary + allowances) - deductions;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public double getAllowances() {
        return allowances;
    }

    public double getDeductions() {
        return deductions;
    }

    public double getNetPay() {
        return netPay;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void recalculatePayroll() {
        this.netPay = (basicSalary + allowances) - deductions;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + department + "," + designation + "," + basicSalary + "," + allowances + ","
                + deductions + "," + netPay;
    }
}
