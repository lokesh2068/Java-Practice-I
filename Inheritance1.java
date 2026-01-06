class Person {
   String name;
   int age;
   void showInfo(){
    System.out.println("Name: "+name);
    System.out.println("Age: "+age);
   } 
}
class Employeee extends Person{
    double salary;
    String jobTitle;
    void showJob(){
        System.out.println("Salary: $"+salary);
        System.out.println("job Title: "+jobTitle);
    }
}
public class Inheritance1{
    public static void main (String[] args){
        Employeee e = new Employeee();
        e.name= "Lokesh Bhatta";
        e.age = 28;
        e.salary = 10000;
        e.jobTitle = "JAVA Developer";
        e.showInfo();
        e.showJob();
    }
}

