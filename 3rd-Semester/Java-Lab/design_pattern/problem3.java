import java.util.HashMap;
import java.util.Scanner;

// Flyweight interface
interface Shape {
    void draw(int x, int y); // extrinsic
}

// Concrete Flyweight
class Circle implements Shape {
    private final String color; // intrinsic

    public Circle(String color) { 
        this.color = color;
    }
    @Override
    public void draw(int x, int y) {
        System.out.println("Circle of color " + color + " at (" + x + "," + y + ")");
    }
}

// Factory to share Circle objects
class ShapeFactory {
    static HashMap<String, Circle> map = new HashMap<>();
    public static Circle getCircle(String color) {
        map.putIfAbsent(color, new Circle(color)); // create only once
        return map.get(color);
    }
}

public class problem3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter color: ");
        String color = sc.next();

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter y: ");
        int y = sc.nextInt();

        Shape circle = ShapeFactory.getCircle(color); // intrinsic shared
        circle.draw(x, y);                             // extrinsic runtime

        System.out.println("Total Circle objects: " + ShapeFactory.map.size());
    }
}
