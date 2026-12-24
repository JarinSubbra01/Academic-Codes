/*4.	Write a program to accept a password from the user and throw ‘Authentication Failure Exception’ if the password is incorrect.  */

import java.util.Scanner;

class AuthFailException extends Exception {
    public AuthFailException(String message) {
        super(message);
    }
}

public class problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPass = "admin123"; 

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        try {
            if (!pass.equals(correctPass)) {
                throw new AuthFailException("Authentication Failure: Incorrect password");
            }
            System.out.println("Login successful!");
        } 
        catch (AuthFailException e) {
            System.out.println(e.getMessage());
        }

    }
}
