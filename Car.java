public class Car{
    int fuelLevel;

    public void refuel(int amount){
        fuelLevel+=amount;
        System.out.println("refueled "+amount+". Current fuel: "+fuelLevel);
    }
    public void drive(int distance){
        int fuelNeeded = distance/20;
        if(fuelLevel>=fuelNeeded){
            fuelLevel -= fuelNeeded;
            System.out.println("Drove "+distance+ " miles. Fuel used: "+fuelNeeded);
        }else{
            System.out.println("Not enough fuel to drive "+ distance+" miles.");
        }

    }
    public static void main(String[] args){
        Car myCar = new Car();
        myCar.fuelLevel = 5;
        myCar.refuel(15);
        myCar.drive(150);
        System.out.println("Remaining fuel: "+myCar.fuelLevel);
    }

}