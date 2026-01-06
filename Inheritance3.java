class Personn{
    String name;
    int age;
    Personn(String name, int age){
        System.out.println("Parent constructor");
        this.name=name;
        this.age=age;
    }
}
class Employ extends Personn{
    double salary;
    Employ(String name, int age, double salary){
        super(name,age);
        System.out.println("Child constructor");
        this.salary = salary;
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Salary: $"+salary );
    }
}
public class Inheritance3{
    public static void main(String[] args){
        Employ e = new Employ ("Lokesh",28,12000);
        

    }
}
