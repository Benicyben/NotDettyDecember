
import java.util.Scanner;
public class PrimeNumber{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int number = scanner.nextInt();

        boolean Prime = true;

        if (number <= 1) {
             Prime = false;
        } else {
           
            for (int i = 2; i * i <= num; i++) {
                if (number % i == 0) {
                     Prime = false; 
                    break;           
                }
            }
        }

        if (Prime) {
            System.out.println(number + " prime number.");
        } else {
            System.out.println(number + " not a prime number.");
        }

        scanner.close();
    }
}












import java.util.Scanner;

public class LunchDatTwo{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secretNumber = 10;
        int guess = 0;

        while (guess != secretNumber) {

            System.out.print("Guess the secret number: ");
            guess = input.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high! Try again.");
            }

            else if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            }

            else {
                System.out.println("Yesssss! Your guess correct!");
            }
        }

        input.close();
    }
}



