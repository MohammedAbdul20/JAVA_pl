package again;
import java.util.Scanner;

public class scan {
    public static void main(String[] args) {
        double height;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your height in cm: ");
        height = scanner.nextDouble();
        System.out.println("Your height is " + height + "cm²");
        scanner.close();
    }
}
