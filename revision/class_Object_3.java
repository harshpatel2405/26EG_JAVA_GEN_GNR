class Employee {
    // *data members
    int id;
    String name;
    int age;
    String dept;
    double salary;

    // * for assigning same values to all the object call
    // * methods / member functions
    // * non parameterised method
    Employee() {
        id = 120;
        name = "Shyam";
        age = 22;
        dept = "Finance";
        salary = 26300;
    }

    // * parameterised method
    Employee(int i, String name, int age, String dept, double salary) {
        id = i;
        this.name = name;
        this.age = age;
        this.dept = dept;
        this.salary = salary;
    }

    void displayData() {
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Department : " + dept);
        System.out.println("Salary : " + salary + "\n");
    }
}

public class class_Object_3 {
    public static void main(String[] args) {
        Employee e = new Employee();
        Employee e1 = new Employee(101, "Vasu", 36, "Admin", 89500);
        e.displayData();
        e1.displayData();
    }
}
