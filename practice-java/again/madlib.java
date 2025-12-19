package again;
import java.util.Scanner;

public class madlib {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String adjective1;
        String noun1;
        String adjective2;
        String verb;
        String noun2;

        System.out.print("enter a adjective: ");
        adjective1 = scanner.nextLine();
        System.out.print("enter a Noun (a person an organisation): ");
        noun1 = scanner.nextLine();
        System.out.print("enter a adjective : ");
        adjective2 = scanner.nextLine();
        System.out.print("enter a verb (a action word) : ");
        verb = scanner.nextLine();
        System.out.print("enter a noun : ");
        noun2 = scanner.nextLine();

        System.out.println("Today was a " + adjective1 +" Day");
        System.out.println("Because " + noun1 + " is dead");
        System.out.println("Some " + adjective2 + "were "+ verb);
        System.out.println("On " + noun2 +" outing themselves as nazis");

        scanner.close();
    }
}
