import java.util.Scanner;

public class quiz {
    public static void main(String[] args) {
        String[] question ={"Name a marvel comics character",
                            "Name a DC comics character",
                            "Name a Image comics character",
                            "Which option is not an operating system",
                            "Which option is not a herbivore"};
        
        String[][] options ={{"1. Batman", "2. Superman", "3. Spiderman", "4. Wonder_Woman"},
                             {"1. Spiderman", "2. Batman", "3. Ironman", "4. Black_Widow"},
                             {"1. Spiderman", "2.Batman", "3. Wonder_Woman", "4. Spawn"},
                             {"1. Windows", "2. Android", "3. Github", "4. MacOs"},
                             {"1. Goat", "2. Lion", "3. Cow", "4. Buffalo"}};
        
        int [] answers = {3, 2, 4, 3, 2};
        int score = 0;
        int guess;
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("*************************");
        System.out.println("Welcome to the quiz game!");
        System.out.println("*************************");

        for(int i = 0 ; i < question.length; i++){
            System.out.println(question[i]);
            for(String option :options[i]){
                System.out.println(option);
            }

            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if(guess == answers[i]){
                System.out.println("*******");
                System.out.println("CORRECT!");
                System.out.println("*******");
                score += 1;
            }
            else{
                System.out.println("WRONG");
            }

        }
        System.out.println("****************************");
        System.out.println("Your fianl score is: " + score);
        System.out.println("Thanks for playing the game ");
        System.out.println("****************************");
        scanner.close();
    }
}
