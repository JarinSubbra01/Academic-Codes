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
  
}
class Normal{   
    Normal(){
        System.out.println("the normal constructor is called");
    }
}
public class problem1{
    public static void main(String[] args) {
        Singleton s1 = Singleton.getObj();
        Singleton s2 = Singleton.getObj();
        if(s1==s2){
            System.out.println("both objects are same");
        }
        else{
            System.out.println("they are different");
        }
        
        Normal n1 = new Normal();
        Normal n2 = new Normal();
        if(n1==n2){
            System.out.println("both objects are same");
        }
        else{
            System.out.println("they are different");
        }
    }
}