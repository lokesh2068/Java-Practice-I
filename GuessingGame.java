import java.util.Scanner;
import java.util.Random;
public class GuessingGame{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int guess;
        System.out.println("Welcome to the Guessing Game!!!");
        System.out.println("I have selected a number between 1 and 10.");
        System.out.println("try to guess it !");

        int secret = rand.nextInt(10)+1;

        do{
            System.out.print("enter your guess: ");
            guess = sc.nextInt();

            if(guess>secret){
                System.out.println("Too HIGH, Try again.");
            }else if (guess<secret){
                System.out.println("Too LOW, Try agian.");
            }
        }
        while (guess != secret);

        System.out.println(" Correct !! The secret number was "+secret);
        sc.close();



    }
}