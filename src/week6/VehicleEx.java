package week6;

abstract class Vehicle {
    String name;
    String colour;

    public Vehicle(String name,String colour) {
        this.name = name;
        this. colour = colour;
    }
    abstract void start();
}

class Bike extends Vehicle{

    public Bike(String name, String colour) {
        super(name, colour);
    }
    @Override
    void start() {
        System.out.printf("bike started");

    }
}
public class VehicleEx {
    public static void main(String[] args) {

        Vehicle obj = new Bike("splendor","blue");
        obj.start();
    }
}
