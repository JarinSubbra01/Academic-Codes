/*3.	Write a program that contains a String array of names (including null values). Use a method to print the length of each name. If a null value is found, catch Null Pointer Exception and display “Null value found”.  */

public class problem3 {
    public static void main(String[] args) {
        
            
            String[] names = {"Asif", "Arman", null, "Shoumo"};
    
            for (String name : names) {
                try {
                    System.out.println(name.length());
                    
                } catch (Exception e) {
                    System.out.println("why null man");
                }
            }
        
    }
}
