/*Write a program to implement the Singleton design pattern to ensure only one instance of a class is created. */

class Singleton{
    private static Singleton obj = null;
    private Singleton(){
        System.out.println("the constructor is called");
    }
    public static Singleton getObj(){
        if(obj == null){
            obj = new Singleton();
        }
        return obj;
    }
    void show(){
        System.out.println("hello from singleton");
    }
}
public class problem1{}