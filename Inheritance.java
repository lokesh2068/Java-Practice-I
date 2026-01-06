class Vehicle{
    String brand;
    int speed;
    void start (){
        System.out.println("Vehicle is starting...");
    }
}
class Car extends Vehicle{
    int wheels=4;
    void horn(){
        System.out.println("Car horn: Beep Beep!");
    }
}

public class Inheritance{
    public static void main(String[] args){
        Car c = new Car();
        c.brand ="Toyota";
        c.speed = 90;
        System.out.println("Brand: "+c.brand);
        System.out.println("Speed: "+c.speed);
        System.out.println("Wheels: "+c.wheels);
        c.start();
        c.horn();
    }
}
