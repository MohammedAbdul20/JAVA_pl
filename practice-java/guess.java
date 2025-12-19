import java.util.Random;
import java.util.Scanner;

public class guess {
    public static void main(String[] args) {
        Random random = new Random();
        int number;
        int min = 1;
        int max = 100;
        int attempts = 0;
        int randomNumber = random.nextInt(min,max + 1);

        Scanner scanner = new Scanner(System.in);
        System.out.printf("The is btw %d and %d\n", min,max);

        do{
            System.out.print("Enter the number: ");
            number = scanner.nextInt();
            attempts++;
            if(number < randomNumber){
                System.out.println("The is lesser go up");
            }
            else if(number> randomNumber){
                System.out.println("TOO HIGH go low");
            }
            else{
                System.out.println("Correct the number was "+ randomNumber);
                System.out.println("no of attempts is " + attempts);
            }
                
        }while(number != randomNumber);
        scanner.close();
    }
}
