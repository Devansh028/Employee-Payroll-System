👨‍💼 Employee Payroll Management System (Java)

A complete Employee Payroll Management System built using Core Java, Object-Oriented Programming, Collections, and File Handling.
This system allows adding employees, updating details, calculating salary slips, and storing all records permanently in employees.txt.

Perfect for learning Java + building strong GitHub project portfolio.

🚀 Features
🧩 Employee Management

Add New Employee

View All Employees

Search Employee by ID

Update Employee Details

Delete Employee

💰 Payroll Features

Calculate Salary Slip

Auto Salary Recalculation

Net Pay = Basic Salary + Allowances – Deductions

Salary Slip Output (Detailed)

🗂 File Persistence

All employee data is stored permanently in:

employees.txt

The file is updated automatically after every operation.

📦 Employee Data Fields

Each employee contains:

Employee ID (auto-generated)

Name

Department

Designation

Basic Salary

Allowances

Deductions

Net Pay

Stored in CSV format.

📁 Folder Structure
EmployeePayroll/
├── src/
│ ├── Main.java
│ ├── Employee.java
│ └── PayrollService.java
│
├── bin/ # Compiled class files
├── employees.txt # Auto-created data file
├── README.md
└── .gitignore

▶️ How to Run the Project
1️⃣ Compile all Java files:
javac -d bin src/\*.java

2️⃣ Run the project:
java -cp bin Main

🧪 Program Menu
=== Employee Payroll Management System ===

1. Add Employee
2. View All Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Generate Salary Slip
7. Exit

📜 Sample Salary Slip Output
--- Salary Slip ---
Employee ID : 104
Name : Devansh Kumar
Department : IT
Designation : Software Engineer
Basic Salary: 50000
Allowances : 6000
Deductions : 4000
Net Pay : 527000

🔮 Future Enhancements

Store Monthly Payroll History

Export Salary Slip to PDF

Role-based Access (Admin / HR)

GUI Version using JavaFX

Database Version using JDBC + MySQL

✨ Author

Devansh Kumar
Java | MERN | Full Stack Developer
