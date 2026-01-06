import java.util.Scanner;
public class Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your first number: ");
        double Num1 = sc.nextDouble();
        System.out.print("enter your second number: ");
        double Num2 = sc.nextDouble();
        sc.nextLine();
        System.out.print("Please choose what kind of operation you want to perform? '+,-,*,/': ");
        String op = sc.nextLine();
        double result;

        switch(op){
            case "+":
            result= Num1+Num2;
            break;
            case "-":
            result = Num1-Num2;
            break;
            case "*":
            result = Num1*Num2;
            break;
            case "/":{
                if (Num2 ==0){
                    System.out.println("the number cannot be divided with 0.. ERRO!!!");
                    return;
                } else {
                    result = Num1/Num2;
                }
            }
            break;
            default:
            System.out.println("invalid operation");
            return;

        }
        System.out.println("Result : "+result);
        sc.close();


    }
}