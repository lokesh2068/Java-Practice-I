public class ConBook {
    String title;
    String author;
    double price;
// No-argument constructor using this()
    public ConBook(){
        this("unknown title","unknown author",0.0);      
    }
  // Parameterized constructor

    public ConBook(String title, String author, double price){
        this.title= title;
        this.author = author;
        this.price = price;
    }
    public void display(){
        System.out.println("Title: "+title);
        System.out.println("Author: "+author);
        System.out.println("Price: $"+price);
    }

    public static void main(String[] args){
        // Using no-argument constructor
        ConBook b1 = new ConBook();
        b1.display();

        System.out.println("--------------------");
        
        // Using parameterized constructor

        ConBook b2 = new ConBook("Harry potter","J.K. Rowling",24.99);
        b2.display();
    }

}