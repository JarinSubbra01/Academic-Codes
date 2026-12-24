/*4.	Write a Java program to define a class Vehicle with a method speedUp(). Create two subclasses: Car and Bicycle, each having an instance variable currentSpeed. In both subclasses, override the speedUp() method to increase the vehicle's speed differently. */
class Vehicle {
    void speedUp() {
        System.out.println("Vehicle is speeding up...");
    }
}

class Car extends Vehicle {
    int currentSpeed = 0;

    void speedUp() {
        currentSpeed += 20;  
        System.out.println("Car speed increased to: " + currentSpeed + " km/h");
    }
}

class Bicycle extends Vehicle {
    int currentSpeed = 0;
    void speedUp() {
        currentSpeed += 5;   
        System.out.println("Bicycle speed increased to: " + currentSpeed + " km/h");
    }
}

public class problem4 {
    public static void main(String[] args) {
        Car car = new Car();
        Bicycle bicycle = new Bicycle();
        car.speedUp();
        bicycle.speedUp();
    }
}
