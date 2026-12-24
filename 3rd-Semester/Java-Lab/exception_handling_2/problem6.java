/*6.	Write a program that defines a class to process a given string by examining each character individually. The class should maintain a running total of all alphabetic characters. If a non-alphabetic character is encountered at any point, the program should throw a custom exception. */

import java.util.Scanner;

class NonAlphaException extends Exception {
    public NonAlphaException(String msg) {
        super(msg);
    }
}

public class problem6 {
    public static void main(String[] args) {
        
        Scanner obj = new Scanner(System.in);
        System.out.println("enter string...");
        String str = obj.nextLine();
        try {
            int cnt = 0;
            for(int i = 0; i<str.length(); i++){
                if(str.charAt(i)>= 'a' && str.charAt(i)<='z'){
                    cnt++;
                }
                else{
                    System.out.println(cnt);
                    throw new NonAlphaException("not alphabet");
                }

            }
            System.out.println(cnt);
            
        } catch (NonAlphaException e) {
            System.out.println(e);
        }
    }
}
