
class Vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
    void stop(){
        System.out.println("Vehicle is stopping");
    }
}
class Car extends Vehicle{
    @Override
    void start(){
        System.out.println("Car is starting");
    }
    @Override
    void stop(){
        System.out.println("Car is stopping");
    }
}
public class Vehicles{
    public static void main(String[] args){
        Vehicle h = new Car();
        h.start();
        h.stop();
    
    }
}