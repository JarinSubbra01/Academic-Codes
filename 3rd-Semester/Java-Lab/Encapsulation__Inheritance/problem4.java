/*4.	Create a base class called “vehicle” that stores number of wheels and speed.  Create the following derived classes – “car” that inherits “vehicle” and also stores number of passengers. “truck” that inherits “vehicle” and also stores the load limit.  Write a main function to create objects of these two derived classes and display all the information about “car” and “truck”. Also compare the speed of these two vehicles - car and truck and display which one is faster. */

// Base class
class Vehicle {
    int wheels;
    double speed;

    Vehicle(int w, double s) {
        wheels = w;
        speed = s;
    }

    void displayVehicleInfo() {
        System.out.println("Number of Wheels: " + wheels);
        System.out.println("Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    int passengers;

    Car(int w, double s, int p) {
        super(w, s); 
        passengers = p;
    }

    void displayCarInfo() {
        displayVehicleInfo();
        System.out.println("Number of Passengers: " + passengers);
    }
}

class Truck extends Vehicle {
    double loadLimit;

    Truck(int w, double s, double l) {
        super(w, s);
        loadLimit = l;
    }

    void displayTruckInfo() {
        displayVehicleInfo();
        System.out.println("Load Limit: " + loadLimit + " tons");
    }
}

public class problem4 {
    public static void main(String[] args) {
        
        Car car = new Car(4, 120.5, 5);
        
        System.out.println("Car Details:");
        car.displayCarInfo();
        

        Truck truck = new Truck(6, 80.0, 15.0);

        System.out.println("\nTruck Details:");
        truck.displayTruckInfo();

        // Compare speeds
        System.out.println("\nSpeed Comparison:");
        if (car.speed > truck.speed)
            System.out.println("The car is faster than the truck.");
        else if (car.speed < truck.speed)
            System.out.println("The truck is faster than the car.");
        else
            System.out.println("Both vehicles have the same speed."); 

    }
}
