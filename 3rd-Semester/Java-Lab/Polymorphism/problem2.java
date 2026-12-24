/*2.	Create a Java class Shape that provides different ways to calculate the area. Include three methods: the first method takes one parameter (side length) to calculate the area of a square, the second method takes two parameters (length and width) to calculate the area of a rectangle, and the third method takes one decimal parameter (radius) to calculate the area of a circle. In the main method, create an object of Shape class. */

class Shape {

    int area(int side) {
        return side * side;
    }

    int area(int length, int width) {
        return length * width;
    }

    double area(float radius) {
        return 3.14159f * radius * radius;
    }
}

public class problem2 {
    public static void main(String[] args) {
        
        Shape shape = new Shape();       
    
        System.out.println("Area of square: " + shape.area(5));
        System.out.println("Area of rectangle: " + shape.area(4, 6));
        System.out.println("Area of circle: " + shape.area(3.0f));
    }
}
