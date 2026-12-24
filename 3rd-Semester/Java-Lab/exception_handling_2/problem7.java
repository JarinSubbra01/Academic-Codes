/*7.	Consider an employee recruitment system that prints the candidate’s name based on the age criteria. The name and age of the candidate are taken as Input. Create two user-defined exceptions named “TooOlder” and “TooYounger” 
i)	If age>45, throw exception “TooOlder”. 
ii)	If age<20, throw exception “TooYounger”. 
iii)	Otherwise, print “Eligible” and print the name of the candidate.  
 */

import java.util.Scanner;

class TooOlder extends Exception{

    public TooOlder(String s) {
        super(s);
    }
    
}
class TooYounger extends Exception{

    public TooYounger(String s) {
        super(s);
    }
    
}

public class problem7 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Name: ");
        String name = obj.nextLine();
        System.out.print("Age: ");
        int age = obj.nextInt();
        try {
            if(age>45) throw new TooOlder("TooOlder");
            else if(age<20 )throw new TooYounger("TooYounger");
            else{
                System.out.println("eligible: "+name);
            }
        } catch (TooYounger | TooOlder e) {
            System.out.println(e);
        }
    }
}
