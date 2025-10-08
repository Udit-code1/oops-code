import java.util.Scanner;
import java.util.ArrayList;

class Employee {
    int id;
    String name;
    double salary;
    int workDays;
    static final double HRA_RATE = 0.10;
    static final double PF_RATE = 0.05;
    static final int DAYS_IN_MONTH = 30;
    public Employee(int id, String name, double sal, int wDays) {
        this.id = id;
        this.name = name;
        this.salary = sal;
        this.workDays = wDays;
    }
    public double calcGross() {
        return calcProrated() + calcHRA();
    }
    public double calcHRA() {
        return calcProrated() * HRA_RATE;
    }
    public double calcNet() {
        return calcGross() - calcPF();
    }
    public double calcPF() {
        return calcProrated() * PF_RATE;
    }
    public double calcProrated() {
        return (salary / DAYS_IN_MONTH) * workDays;
    }
}
public class PayrollSystem {
    public static Scanner sc = new Scanner(System.in);
    static ArrayList<Employee> list = new ArrayList<>();
    static void add() {
        System.out.println("\n--- Add New Employee ---");
        System.out.print("Enter Employee ID: ");
        int id = getInt();
        for (Employee emp : list) {
            if (emp.id == id) {
                System.out.println("Error: Employee with ID " + id + " already exists. Operation cancelled.");
                return;
            }
        }
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Basic Monthly Salary (in ₹): ");
        double sal = getDbl();
        System.out.print("Enter Days Worked this month (out of 30): ");
        int wDays = getWkDays();
        Employee newEmp = new Employee(id, name, sal, wDays);
        list.add(newEmp);
        System.out.println(" Employee " + name + " added successfully!");
    }
    static void calcSlip() {
        if (list.isEmpty()) {
            System.out.println(" No employees registered yet. Please add an employee first.");
            return;
        }
        System.out.print("Enter Employee ID to generate payslip: ");
        int id = getInt();
        for (Employee emp : list) {
            if (emp.id == id) {
                print(emp);
                return;
            }
        }
        System.out.println(" Employee with ID " + id + " not found.");
    }
    static double getDbl() {
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a valid number: ");
            sc.nextLine();
        }
        double val = sc.nextDouble();
        sc.nextLine();
        return val;
    }
    static int getInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. Please enter a whole number: ");
            sc.nextLine();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }
    static int getWkDays() {
        int days = -1;
        while (days < 0 || days > 30) {
            days = getInt();
            if (days < 0 || days > 30) {
                System.out.print("Days worked must be between 0 and 30. Enter again: ");
            }
        }
        return days;
    }

    public static void main(String[] args) {
        System.out.println("--- Employee Payroll System ---");
        while (true) {
            System.out.println("\nSelect an operation:");
            System.out.println("1. a. Add new employee");
            System.out.println("2. b. Update employee details");
            System.out.println("3. c/e. Calculate and Generate Payslip");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");
            if (sc.hasNextInt()) {
                int ch = sc.nextInt();
                sc.nextLine();
                switch (ch) {
                    case 1:
                        add();
                        break;
                    case 2:
                        update();
                        break;
                    case 3:
                        calcSlip();
                        break;
                    case 4:
                        System.out.println("Exiting Payroll System. Goodbye! ");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine();
            }
        }
    }

    static void print(Employee emp) {
        double prorated = emp.calcProrated();
        double hra = emp.calcHRA();
        double pf = emp.calcPF();
        double gross = emp.calcGross();
        double net = emp.calcNet();
        System.out.println("\n=======================================");
        System.out.printf("   PAYSLIP FOR: %s (ID: %d)\n", emp.name, emp.id);
        System.out.println("=======================================");
        System.out.printf("Basic Monthly Salary: \t₹%.2f\n", emp.salary);
        System.out.printf("Days Worked (out of 30): \t%d\n", emp.workDays);
        System.out.println("\n--- Earnings ---");
        System.out.printf("Prorated Basic Pay: \t₹%.2f\n", prorated);
        System.out.printf("HRA (10%%): \t\t₹%.2f\n", hra);
        System.out.println("\n--- Deductions (d) ---");
        System.out.printf("PF (5%%): \t\t₹%.2f\n", pf);
        System.out.println("\n--- Net Salary (c) ---");
        System.out.printf("GROSS Salary: \t\t₹%.2f\n", gross);
        System.out.printf("NET Salary: \t\t₹%.2f\n", net);
        System.out.println("=======================================");
    }

    static void update() {
        if (list.isEmpty()) {
            System.out.println(" No employees registered yet to update.");
            return;
        }
        System.out.println("\n--- Update Employee Details ---");
        System.out.print("Enter Employee ID to update: ");
        int id = getInt();
        Employee empToUpdate = null;
        for (Employee emp : list) {
            if (emp.id == id) {
                empToUpdate = emp;
                break;
            }
        }
        if (empToUpdate == null) {
            System.out.println(" Employee with ID " + id + " not found.");
            return;
        }
        System.out.println("\nEmployee found: " + empToUpdate.name + " (ID: " + id + ")");
        System.out.println("1. Name (Current: " + empToUpdate.name + ")");
        System.out.printf("2. Salary (Current: ₹%.2f)\n", empToUpdate.salary);
        System.out.println("3. Work Days (Current: " + empToUpdate.workDays + ")");
        System.out.print("Enter field number (1-3) to update, or 0 to cancel: ");
        int fieldChoice = getInt();
        boolean updated = false;
        switch (fieldChoice) {
            case 1:
                System.out.print("Enter New Name: ");
                empToUpdate.name = sc.nextLine();
                updated = true;
                break;
            case 2:
                System.out.print("Enter New Basic Monthly Salary (in ₹): ");
                empToUpdate.salary = getDbl();
                updated = true;
                break;
            case 3:
                System.out.print("Enter New Days Worked this month (out of 30): ");
                empToUpdate.workDays = getWkDays();
                updated = true;
                break;
            case 0:
                System.out.println("Update cancelled.");
                return;
            default:
                System.out.println("Invalid choice. No updates were made.");
                return; 
        }
        if (updated) {
            System.out.println("Employee ID " + id + " updated successfully!");
        }
    }
}