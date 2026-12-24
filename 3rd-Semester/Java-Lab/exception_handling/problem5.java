/*5.	Write a program to raise “Registration Failed Exception” if username is less than 6 characters or password does not match with the confirm password. */

import java.util.Scanner;

class RegFailException extends Exception {
    public RegFailException(String msg) {
        super(msg);
    }
}
public class problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String user = sc.nextLine();

        System.out.print("Enter password: ");
        String pass = sc.nextLine();

        System.out.print("Confirm password: ");
        String cpass = sc.nextLine();

        try {
            if (user.length() < 6) {
                throw new RegFailException("Registration Failed: Username must be at least 6 characters");
            }
            if (!pass.equals(cpass)) {
                throw new RegFailException("Registration Failed: Passwords do not match");
            }
            System.out.println("Registration successful!");
        } 
        catch (RegFailException e) {
            System.out.println(e.getMessage());
        }

    }
}


