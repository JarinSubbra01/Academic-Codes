/*1.	Create a Java class Calculator that provides different ways to perform addition. Include three methods: The first method takes two integer numbers, the second method takes three integer numbers, and the third method takes two double numbers. In the main method, create an object of Calculator class. */

class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class problem1 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Sum of 2 integers: " + calc.add(5, 10));
        System.out.println("Sum of 3 integers: " + calc.add(5, 10, 15));
        System.out.println("Sum of 2 doubles: " + calc.add(4.5, 6.7));
    }
}
