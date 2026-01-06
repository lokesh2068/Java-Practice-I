public class Method{
    public static double multiply(double a, double b){
           return a*b;

    }
    public static String myname(String name){
        return name;

    }
    public static boolean isAdult(int age){
        if (age > 18){
            return true;
        } else{
            return false;
        }
    }

    public static void fullInfo(String name, int age, String country){
        System.out.println("Hey! This is "+name+" "+age+" years old and I am from "+country);
    }
 
    public static void main(String[] args){
        double result = multiply(10.5,2.5);
        System.out.println(" your result of multiplication = "+result);
        String resultName = myname("Lokesh Bhatta");
        System.out.println("My name is "+resultName);
        System.out.println(isAdult(10));
        System.out.println(isAdult(20));
        System.out.println(isAdult(18));

        fullInfo("John",28,"USA");





    }
}