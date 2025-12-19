import java.util.Random;
import java.util.Scanner;

public class dice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int dice;
        int total = 0 ;

        System.out.print("how may dices do you want to roll: ");
        dice = scanner.nextInt();
        if (dice > 0){

            for (int i = 0 ; i < dice; i ++){
                int face = random.nextInt(1,7);
                System.out.println(face);
                die(face);

                total += face;
            }

        System.out.println("the total is "+total);
        }

        else{
            System.out.println("the dice sould be greater than 0");
        }
        
    }
    static void die(int face){
        String face1 = """
                        -------
                       |       |
                       |   ●   |
                       |       |
                        -------
                       """;
        String face2 = """
                        -------
                       | ●     |
                       |       |
                       |     ● |
                        -------
                       """;   
        String face3 = """
                        -------
                       | ●     |
                       |   ●   |
                       |     ● |
                        -------
                       """;    
        String face4 = """
                        -------
                       | ●   ● |
                       |       |
                       | ●   ● |
                        -------
                       """;   
        String face5 = """
                        -------
                       | ●   ● |
                       |   ●   |
                       | ●   ● |
                        -------
                       """;      
        String face6 = """
                        -------
                       | ●   ● |
                       | ●   ● |
                       | ●   ● |
                        -------
                       """;  
        switch (face) {
            case 1 -> System.out.print(face1);
            case 2 -> System.out.print(face2);
            case 3 -> System.out.print(face3);
            case 4 -> System.out.print(face4);
            case 5 -> System.out.print(face5);
            case 6 -> System.out.print(face6);
            default -> System.out.println("Invalid roll");
        }  
    }
}
