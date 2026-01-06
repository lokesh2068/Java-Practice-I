public class ConstructorCar{
    String brand;
    String model;
    double price;
    //Constructor 1: No parameters (default constructor)
    public ConstructorCar(){
        brand = "unknown";
        model = "unknown";
        price = 0.0;
    }
    // Constructor 2: With parameters
    public ConstructorCar(String brand,String model,double price){
        this.brand = brand;
        this.model=model;
        this.price = price;
    }
    // Method to display details
    public void displayDetails(){
        System.out.println("brand: "+brand);
        System.out.println("Model: "+model);
        System.out.println("Price: "+ price);
    }

    public static void main(String[] args){
        //// Using default constructor
        ConstructorCar c1 = new ConstructorCar();
        c1.displayDetails();

        System.out.println("-----------------------------------------------------------------");

        // Using parameterized constructor

        ConstructorCar c2 = new ConstructorCar("Toyota","Camry",8000);
        c2.displayDetails();
    }
}