/*3.	Write a Java program to define a class Employee with instance variables name and id, along with a method calculateSalary(). Create two subclasses, Worker and Supervisor, each having additional instance variables baseSalary and bonus. In both subclasses, override the calculateSalary() method to compute and return the salary. */


class Employee {
    String name;
    int id;

    Employee(String n, int i) {
        name = n;
        id = i;
    }

    double calculateSalary() {
        return 0.0;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
}

class Worker extends Employee {
    double baseSalary;
    double bonus;

    Worker(String n, int i, double b, double bn) {
        super(n, i);
        baseSalary = b;
        bonus = bn;
    }

    double calculateSalary() {
        return baseSalary + bonus;
    }
}

class Supervisor extends Employee {
    double baseSalary;
    double bonus;

    Supervisor(String n, int i, double b, double bn) {
        super(n, i);
        baseSalary = b;
        bonus = bn;
    }

    double calculateSalary() {
        return baseSalary + bonus;
    }
}
public class problem3 {
    public static void main(String[] args) {
        
        Worker w = new Worker("Asif", 242311099, 15000, 2000);
        w.display();
        System.out.println("Salary: " + w.calculateSalary());


        Supervisor s = new Supervisor("Subbra", 242311092, 20000, 5000);
        s.display();
        System.out.println("Salary: " + s.calculateSalary());
    }
}
