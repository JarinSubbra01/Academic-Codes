/*1.	Write a program that allows the user to enter an index number and displays the value stored at that position in a predefined array. If the index is invalid then catch the Array Index Out Of Bounds Exception and display “Index out of range”.  */

import java.util.Scanner;

public class problem1 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50}; 
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an index number: ");
        int index = sc.nextInt();

        try {
            System.out.println("Value at index " + index + " is: " + numbers[index]);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of range");
        }

    }
}