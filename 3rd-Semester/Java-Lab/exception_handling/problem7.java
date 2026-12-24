/*7.	Consider an employee recruitment system that prints the candidate’s name based on the age criteria. The name and age of the candidate are taken as Input. Create two user-defined exceptions named “TooOlder” and “TooYounger” 
i)	If age>45, throw exception “TooOlder”. 
ii)	If age<20, throw exception “TooYounger”. 
iii)	Otherwise, print “Eligible” and print the name of the candidate.  
 */

import java.util.Scanner;

class TooOlder extends Exception {
    public TooOlder(String msg) {
        super(msg);
    }
}


class TooYounger extends Exception {
    public TooYounger(String msg) {
        super(msg);
    }
}

public class problem7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter candidate name: ");
        String name = sc.nextLine();

        System.out.print("Enter candidate age: ");
        int age = sc.nextInt();

        try {
            if (age > 45) {
                throw new TooOlder("TooOlder Exception: Age exceeds the limit");
            } else if (age < 20) {
                throw new TooYounger("TooYounger Exception: Age below the limit");
            } else {
                System.out.println("Eligible");
                System.out.println("Candidate Name: " + name);
            }
        } 
        catch (TooOlder | TooYounger e) {
            System.out.println(e.getMessage());
        }
    }
}
