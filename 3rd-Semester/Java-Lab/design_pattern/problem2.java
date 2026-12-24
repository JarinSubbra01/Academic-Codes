interface Shape{
    void draw();
}
class Circle implements Shape{
    @Override
    public void draw(){
        System.out.println("Circle is drawn");
    }
}
class Rectangle implements Shape{
    @Override
    public void draw(){
        System.out.println("Rectangle is drawn");
    }
}

class Factory{
    public static Shape getobj(String type){
        if(type.equalsIgnoreCase("circle")){
            return new Circle();
        }
        else if(type.equalsIgnoreCase("rectangle")){
            return new Rectangle();
        }
        return null;
    }
}

public class problem2 {
    public static void main(String[] args) {
        Shape s1 = Factory.getobj("circle");
        Shape s2 = Factory.getobj("rectangle");
        s1.draw();
        s2.draw();
    }
}
