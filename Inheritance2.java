class Shape{
    String color;
}
class Circle extends Shape{
    double radius;
    void printArea(){
        double area = Math.PI*radius*radius;
        System.out.println("Circle Area: "+area);
    }  
}
class Rectangle extends Shape{
    double length;
    double width;
    void printArea(){
         double area = length*width;
         System.out.println(" Rectangle Area: "+area);
    }
}
public class Inheritance2{
    public static void main (String[] args){
        Circle c = new Circle();
        c.color = "Red";
        c.radius = 2.5;
        c.printArea();

        Rectangle r = new Rectangle();
        r.color = "Green";
        r.length = 3.5;
        r.width = 1.5;
        r.printArea();
    
    } 
    
}
