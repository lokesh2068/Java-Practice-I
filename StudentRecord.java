import java.util.Scanner;
public class StudentRecord {
    String name;
    int rollNumber;
    double marks;
    public StudentRecord(String name, int rollNumber,double marks){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }
    public void display (){
        System.out.println("Name: "+name);
        System.out.println("Roll Number: "+rollNumber);
        System.out.println("Marks: "+marks);
    }
    public boolean isPassed(){
        return marks>=60;
    }

    public static void main(String[] args){
      Scanner input = new Scanner(System.in);
      StudentRecord[] students = new StudentRecord[100];
      
      int studentCount = 0;
      int choice;
      do{
        System.out.println("------Student Record System-----");
        System.out.println("1. Add Student");
        System.out.println("2. show all Students");
        System.out.println("3. Search by Roll Number");
        System.out.println("4. Exit");
        System.out.println();
        System.out.print("Enter your choice: ");
        choice = input.nextInt();
        
        if(choice == 1){
            System.out.println("Enter name: ");
            input.nextLine();
            String name = input.nextLine();

            System.out.println("Enter roll  number: ");
            int roll = input.nextInt();

            System.out.println("Enter marks: ");
            double marks = input.nextDouble();

            StudentRecord s = new StudentRecord(name, roll, marks);
            students[studentCount]=s;
            studentCount++;
            System.out.println("Student added successfully!");
            System.out.println("------------------------------"); 
        }else if (choice == 2){
            if(studentCount==0){
                System.out.println(" No students added yet.");
                System.out.println("------------------------------");
            } else {
                System.out.println("All students ");
                for(int i=0; i<studentCount;i++){
                    students[i].display();
                    System.out.println("Passed? "+students[i].isPassed());
                    System.out.println("------------------------------"); 
                }
            }
        }
        else if (choice == 3){
            System.out.println("Enter roll number to search: ");
            int searchRoll = input.nextInt();

            boolean found = false;
            for( int i=0; i<studentCount;i++){
                if(students[i].rollNumber == searchRoll){
                    System.out.println("Student found: ");
                    students[i].display();
                    System.out.println("passed?: "+students[i].isPassed());
                    System.out.println("------------------------------"); 
                    found = true;
                    break;
                }
            }
            if(!found){
                System.out.println("No student with that roll number.");
                System.out.println("------------------------------");
            }
        }
        else if (choice == 4){
            System.out.println("Exiting.....Goodbye!");
            System.out.println("------------------------------");
        }
      } while (choice!=4);
      input.close();

    }
    
}
