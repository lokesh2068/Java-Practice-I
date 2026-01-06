public class Student{
    String name;
    int rollNumber;
    double marks;

public void displayDetails(){
        System.out.println("I am "+name+". My Roll number is "+rollNumber+" and I got "+marks+" marks");
    }
public boolean isPassed(){
    return marks>40; 
}

public static void main(String[] args){
    Student s1 = new Student();

    s1.name = "Prerana";
    s1.rollNumber = 1;
    s1.marks = 98.25;
    s1.displayDetails();
    System.out.println("Passed : "+ s1.isPassed());
   
    


}

}