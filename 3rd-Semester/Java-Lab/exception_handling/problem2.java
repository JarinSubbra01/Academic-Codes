/*2. Write a Java program that allows the user to enter two integer numbers and divides the first number by the second number. If the second integer number is zero, catch the Arithmetic Exception and display “Division by zero is not allowed”.  */

import java.util.Scanner;

public class problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second integer: ");
        int num2 = sc.nextInt();

        try {
            int result = num1 / num2;
            System.out.println("Result: " + result);
        } 
        catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed");
        }
    }
}
