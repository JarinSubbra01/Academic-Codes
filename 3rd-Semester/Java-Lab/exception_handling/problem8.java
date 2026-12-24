/*8.	Consider a Quiz Management System, where a user needs to answer 5 questions. If any of the answer is wrong, throw an exception “NotCorrectException”. If the answer is correct give a message “good! The answer is correct”. */

import java.util.Scanner;

class NotCorrectException extends Exception {
    public NotCorrectException(String msg) {
        super(msg);
    }
}

public class problem8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] ansKey = {"A", "B", "C", "D", "A"};

        try {
            for (int i = 0; i < ansKey.length; i++) {
                System.out.print("Q" + (i + 1) + " answer: ");
                String ans = sc.nextLine().trim().toUpperCase();

                if (!ans.equals(ansKey[i])) {
                    throw new NotCorrectException("NotCorrectException: Wrong answer!");
                } else {
                    System.out.println("Good! The answer is correct.");
                }
            }
            System.out.println("Congratulations! All answers are correct.");
        } 
        catch (NotCorrectException e) {
            System.out.println(e.getMessage());
        }

    }
}
