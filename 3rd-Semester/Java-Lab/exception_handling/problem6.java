/*6.	Write a program that defines a class to process a given string by examining each character individually. The class should maintain a running total of all alphabetic characters. If a non-alphabetic character is encountered at any point, the program should throw a custom exception. */

class NonAlphaException extends Exception {
    public NonAlphaException(String msg) {
        super(msg);
    }
}

public class problem6 {
    private String text;
    private int alphaCount = 0;

    public problem6(String text) {
        this.text = text;
    }

    public void process() {
        try {
            for (char ch : text.toCharArray()) {
                if (Character.isLetter(ch)) {
                    alphaCount++;
                } else {
                    throw new NonAlphaException("Non-alphabetic character found: " + ch);
                }
            }
            System.out.println("Total alphabetic characters: " + alphaCount);
        } 
        catch (NonAlphaException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        problem6 sp = new problem6("Hello123"); 
        sp.process();
    }
}
