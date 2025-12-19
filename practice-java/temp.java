import java.util.Scanner;

public class temp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String choice ;
        double temprature;
        
        System.out.print("Enter the temparature: ");
        temprature = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("What do you want to your temprature to be (F/C): ");
        choice = scanner.nextLine().toUpperCase();

        double temp = (choice.equals("F"))   ?   (temprature * 5/9) + 32 : (temprature  - 32) * 5/9;
        System.out.printf("the temp is: %.1f°%s",temp, choice);

        scanner.close();
    }
}
