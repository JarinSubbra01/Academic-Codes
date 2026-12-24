/*3.	Create a base class Building that stores the number of floors of a building and, number of rooms. Create a derived class House that inherits Building and also stores the number of bedrooms and kitchens. Demonstrate the working of the classes. */
class building{
    protected int floors,rooms;
    building(int floors, int rooms){
        this.floors=floors;
        this.rooms=rooms;
    }
    void showBuilding() {
        System.out.println("Number of Floors: " + floors);
        System.out.println("Number of Rooms: " + rooms);
    }
}

class house extends building{
    private int bed,kit;
    house(int floors, int rooms, int bed, int kit){
        super(floors,rooms);
        this.bed=bed;
        this.kit=kit;
    }
    void showHouse(){
        System.out.println("Number of Bedrooms: " + bed);
        System.out.println("Number of Kitchens: " + kit);
    }
}

public class problem3 {
    public static void main(String[] args) {
        
        house h = new house(2,4,3,1);
        h.showBuilding();
        h.showHouse();

    }
}
