/*
 * 1.	Create a Grader class with an instance variable marks, and a letterGrade() method to return the letter grade based on the marks. Create an object of Grader class and ensure that the marks is not negative and is not greater than 100.
 */

import java.util.Scanner;

class Grader{
    int marks;
    Grader(int marks){
        this.marks=marks;
    }
    String letterGrade(){
        if(marks>=90) return "A";
        else if(marks>=70) return "B";
        else if(marks>=50) return "C";
        else if(marks>=33) return "D";
        else return "F";
    }
}

public class problem1{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter your marks: ");
        int marks = obj.nextInt();
        if(marks<0 || marks>100){
            System.out.println("invalid mark");
            return;
        }
        
        Grader grade = new Grader(marks);
        System.out.println(grade.letterGrade());
    }
}