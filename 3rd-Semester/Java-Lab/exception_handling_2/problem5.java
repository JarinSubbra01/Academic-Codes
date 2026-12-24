/*5.	Write a program to raise “Registration Failed Exception” if username is less than 6 characters or password does not match with the confirm password. */

import java.util.Scanner;

class RegistrationFailedException extends Exception{
    RegistrationFailedException(String msg){
        super(msg);
    }
}

public class problem5 {
    public static void main(String[] args) {
        try {
            Scanner obj = new Scanner(System.in);
            String pass = "subbra123";
            System.out.println("Enter username...");
            String input = obj.nextLine();
            System.out.println("enter password...");
            String password = obj.nextLine();
            if(input.length()>5 && password.equals(pass) == true){
                System.out.println("login successfull");
            }
            else{
                throw new RegistrationFailedException("RegistrationFailedException");
            }
            
        } catch (RegistrationFailedException e) {
            System.out.println(e);
        }


    }
}


