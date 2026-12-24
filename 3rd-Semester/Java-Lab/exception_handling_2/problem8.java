/* 8.Consider a Quiz Management System, where a user needs to answer 5 questions. If any of the answer is wrong, throw an exception “NotCorrectException”. If the answer is correct give a message “good! The answer is correct”. */

import java.util.Scanner;

class NonAlphaException extends Exception{

    public NonAlphaException(String str) {
        super(str);
    }
    
}

public class problem8 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        String ans[] = {"a","b","c","d","e"};
        try {
            for(int i=0; i<ans.length; i++){
                String input = obj.nextLine();
                if(input.equals(ans[i]) != true){
                    throw new NonAlphaException("wrong");
                }
                else{
                    System.out.println("right answer");
                }
            }
        } catch (NonAlphaException e) {
            System.out.println(e);
        }

    }
}
