import java.util.Random;
import java.util.Scanner;

public class rpcgame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String userChoice ;
        String computerChoice;
        boolean keepPlayin = true;
        String state;

        String[] choices = {"rock", "paper", "scissors"};
        System.out.println("welcome to raock paper scissor game");
        
        while (keepPlayin) {
            System.out.print("enter your choice (rock, paper, scissors): ");
            userChoice = scanner.nextLine();

            if(!userChoice.equals("rock")&& 
            !userChoice.equals("paper") && 
            !userChoice.equals("scissors")){
                System.out.println("Invalid choice");
                continue;
            }

            computerChoice = choices[random.nextInt(3)];
            System.out.println("computer choice: "+computerChoice);

            if (userChoice.equals(computerChoice)) {
                System.out.println("it's a tie");
            }
            else if ((userChoice.equals("rock") && computerChoice.equals("scissors"))
                    || (userChoice.equals("paper") && computerChoice.equals("rock"))
                    || (userChoice.equals("scissors") && computerChoice.equals("paper"))) {
                        System.out.println("you Win");
            }
            else{
                System.out.println("you lose");

            }
            System.out.print("Do you want to continue (yes/no): ");
            state = scanner.nextLine();

            if(!state.equals("yes")){
                System.out.println("okay goodbye");
                keepPlayin = false;
            }
        }
    }
}
