import java.util.Scanner;

class Employee {

    private int empId;
    private String empName;
    private double basicSalary;

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public double calculateSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
        return basicSalary + hra + da;
    }
}

public class EmployeeApp {   // 👈 must match file name

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {

            employees[i] = new Employee();

            System.out.println("\nEnter details for Employee " + (i + 1));

            System.out.print("Enter Employee ID: ");
            employees[i].setEmpId(sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            employees[i].setEmpName(sc.nextLine());

            System.out.print("Enter Basic Salary: ");
            employees[i].setBasicSalary(sc.nextDouble());
            sc.nextLine();
        }

        System.out.println("\n--- Employee Payroll Details ---\n");

        for (int i = 0; i < n; i++) {
            System.out.println("Employee ID   : " + employees[i].getEmpId());
            System.out.println("Employee Name : " + employees[i].getEmpName());
            System.out.println("Total Salary  : " + employees[i].calculateSalary());
            System.out.println();
        }

        sc.close();
    }
}