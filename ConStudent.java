public class ConStudent{
    String name;
    int age;
    double marks;
    public ConStudent(String name, int age, double marks){
        this.name=name;
        this.age=age;
        this.marks=marks;
    }

    public void display(){
      System.out.println("Name: "+name);
      System.out.println("Age: "+age);
      System.out.println("Marks: "+marks);  
    }
    public static void main(String[] args){
        ConStudent s = new ConStudent("Lokesh",28,100);
        s.display();
     
    }
}