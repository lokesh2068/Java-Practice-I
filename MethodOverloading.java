public class MethodOverloading {
    public static int square (int a){
        return a*a;
    }
    public static double square (double a){
        return a*a;
    }
    public static double square (double a, double b){
        return a*b;
    
    }
    public static void printInfo(String name){
        System.out.println("Hey! I am "+name);
    }
    public static void printInfo(String name, int age){
        System.out.println("Hey! this is "+name+" and I am "+age+" years old.");
    }
    public static void printInfo( String name, int age, String country){
        System.out.println("Hey!! I am "+name+" "+age+" years old and I am from "+country);
    }
    //method overloading to find the max number 

    public static int max(int a, int b){
        if(a>b){
            return a;
        }else{
             return b;
        }      
    }
    public static int max(int a, int b, int c){
        if(a >b && a>c){
            return a;
        } else if (b>a && b>c){
            return b;
        } else{
            return c;
        }
        }
    public static double max(double a, double b){
        if(a>b){
            return a;
        }else{
            return b;
        }
    }
    // area of circle,rectabgle and square
    public static double area(double r){
        return((22/7)*r*r);
    }
    public static double area(double length, double width){
        return(length*width);
    }
    public static int area(int l){
        return(l*l);
    }

public static void main(String[] agrs){
    System.out.println(square(5));
    System.out.println(square(5.5));
    System.out.println(square(3,4));
    printInfo("Lokesh");
    printInfo("prerana khatiwada",27);
    printInfo("Lokesh bhatta",27,"Nepal");

    // now printing the largest number 
    System.out.println("Max of 5 and 2 = "+max(5,2));
    System.out.println("Max of 12 , 6 and 21 = "+max(12,6,21));
    System.out.println("Max of 6.25 and 6.75 = "+max(6.25,6.75));

    //printing area
    System.out.println("Area of circle = "+area(2.4));
    System.out.println("Area of rectangle = "+area(5,6));
    System.out.println("Area of square ="+area(5));
}
}
