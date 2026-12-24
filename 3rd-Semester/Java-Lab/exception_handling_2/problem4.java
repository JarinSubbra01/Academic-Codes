/*4.	Write a program to accept a password from the user and throw ‘Authentication Failure Exception’ if the password is incorrect.  */

import java.util.Scanner;

class fail extends Exception{
    fail(String msg){
        super(msg);
    }
}

public class problem4 {
    public static void main(String[] args) {
        try{
            Scanner obj = new Scanner(System.in);
            String pass = "subbra123";
            System.out.print("enter pass: ");
            String check = obj.nextLine();
            if(check.equals(pass) != true){
                throw new fail("the hell did you typed");
            }
            else{
                System.out.println("correct password");
            }
        }
        catch(fail e){
            System.out.println(e);

        }
    }
}
