package again;

import java.util.Scanner;

public class weight {
    public static void main(String[] args) {

        double weight;
        double kgToLbs;
        double lbsToKg;
        int choice;
        
        System.out.println("welcome to weight conversion");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your choice if you want to convert lbs to kg or kg to lbs (Enter 1 or 2): ");

        choice = scanner.nextInt();   

        if (choice == 1){
            System.out.print("Enter your weight in kilograms: ");
            weight = scanner.nextDouble();
            kgToLbs = weight * 2.20462;
            System.out.printf("the  weight in punds is %.2f", kgToLbs);

        }
        else if (choice == 2){
            System.out.print("Enter your weight in pounds: ");
            weight = scanner.nextDouble();
            lbsToKg = weight * 0.453592;
            System.out.printf("the  weight in kgs is %.2f", lbsToKg);
        }       
        else{
            System.out.println("fuck you invalid choice");
        }     
        scanner.close();
    }
}
