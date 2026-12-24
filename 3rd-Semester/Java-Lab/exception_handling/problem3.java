/*3.	Write a program that contains a String array of names (including null values). Use a method to print the length of each name. If a null value is found, catch Null Pointer Exception and display “Null value found”.  */

public class problem3 {
    public static void main(String[] args) {
        String[] names = {"Jarin", "Tasnia", null, "Subbra"};

        for (String name : names) {
            printLength(name);
        }
    }

    static void printLength(String name) {
        try {
            System.out.println("Length: " + name.length());
        } 
        catch (NullPointerException e) {
            System.out.println("Null value found");
        }
    }
}
