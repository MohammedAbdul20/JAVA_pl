import java.util.Scanner;

public class ternar {
    public static void main(String[] args) {
        String name;

        Scanner scanner = new Scanner(System.in);
        System.out.print("enter your name: ");
        name = scanner.nextLine();
        String isRacist = (name.equalsIgnoreCase("nigga")) ? "racist":"Nice";
        System.out.println(isRacist);
    }
}
