import java.util.Scanner;

/*1.	Write a program that allows the user to enter an index number and displays the value stored at that position in a predefined array. If the index is invalid then catch the Array Index Out Of Bounds Exception and display “Index out of range”. */


public class exception1 {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        System.out.println("enter an index= ");
        Scanner obj=new Scanner(System.in);
        int index=obj.nextInt();

        try {
            System.out.println("element at that index is "+arr[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e);
        }

    }
}