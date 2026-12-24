class Singleton{
    private static Singleton obj = null;
    private Singleton(){
        System.out.println("Constructor is called");
    }
    public static Singleton getObj(){
        if(obj == null){
            obj = new Singleton();
        }
        return obj;
    }
}

public class problemm1 {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getObj();
        Singleton s2 = Singleton.getObj();
        if(s1==s2){
            System.out.println("same");
        }
        else{
            System.out.println("different");
        }
    }
}
