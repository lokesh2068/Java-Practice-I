public class Product{
    int id;
    String name;
    double price;
    double discount;

    public double finalPrice(){
        return price-(price*discount)/100;   

    }
    public void display(){
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("Price: $"+price);
        System.out.println("Discount: "+discount+" %");
        System.out.println("Price after discount: $"+finalPrice());
    }
    public static void main(String[] args){
        Product p1 = new Product();
        p1.id = 15;
        p1.name = "Dell pro 16 plus ";
        p1.price = 1799;
        p1.discount = 5;
        p1.display();

    }
}