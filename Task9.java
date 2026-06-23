package day1;

class Employee {
    int employeeId;
    String employeeName;
    String department;
    double salary;

    Employee(int employeeId, String employeeName,
             String department, double salary) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
    }
}

public class Ex9 {
    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Arul", "IT", 35000);

        e1.displayEmployee();
    }
}