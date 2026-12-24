/*1.	Write a Java program to create an abstract class Shape with abstract methods getarea() and getperimeter(). Create subclasses Rectangle and Circle that extend the Shape class and implement all the abstract methods. */

abstract class Shape {
    abstract double getarea();

    abstract double getperimeter();
}

class Rectangle extends Shape {
    int a, b;

    Rectangle(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    double getarea() {
        return a * b;
    }

    double getperimeter() {
        return 2 * (a + b);
    }
}

class Circle extends Shape {
    int r;

    public Circle(int r) {
        this.r = r;
    }

    @Override
    double getarea() {
        return 3.1416 * r * r;
    }

    @Override
    double getperimeter() {
        return 2 * 3.1416 * r;
    }

}

public class problem1 {
    public static void main(String[] args) {
        Circle c = new Circle(10);
        Rectangle r = new Rectangle(10, 20);
        System.out.println("circle area: " + c.getarea());
        System.out.println("Rectangle area: " + r.getarea());
        System.out.println("circle perimeter: " + c.getperimeter());
        System.out.println("Rectangle perimeter: " + r.getperimeter());

        
    }
}