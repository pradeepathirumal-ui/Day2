package day1;

class PersonSuper {

    String name;
    int age;

    PersonSuper(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class EmployeeSuper extends PersonSuper {

    int employeeId;
    String department;

    EmployeeSuper(String name, int age,
                  int employeeId, String department) {

        super(name, age);

        this.employeeId = employeeId;
        this.department = department;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department);
    }
}

public class Taskk10 {

    public static void main(String[] args) {

        EmployeeSuper e = new EmployeeSuper(
                "Pradeepa", 20, 101, "Java");

        e.display();
    }
}