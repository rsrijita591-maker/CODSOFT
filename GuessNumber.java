import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;

        int guess = 50;

        System.out.println("Guess a number between 1 to 100");

        while (guess != number) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess > number) {
                System.out.println("Too high");
            } 
            else if (guess < number) {
                System.out.println("Too low");
            } 
            else {
                System.out.println("guessed the correct number ");
            }
        }

        sc.close();
    }
}

