import java.util.Scanner;

public class bank {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        

        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            System.out.println("*********************");
            System.out.println("Welcome to the bank! ");
            System.out.println("*********************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdrawal");
            System.out.println("4. Exit");
            System.out.println("*********************");

            System.out.print("what do you want to do: ");
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance = balance + deposit();
                case 3 -> balance = balance - withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid choice!");
            }
        }
        System.out.println("##########################");
        System.out.println("thank you have a nice day ");
        System.out.println("##########################");

        scanner.close();
    }
    static void showBalance(double balance){
        System.out.println("********************");
        System.out.printf("$%.2f\n", balance);
    }
    static double deposit(){

        double amount;

        System.out.print("What's your amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount < 0){
            System.out.println("amount can't be negative");
            return 0;
        }
        
        else{
            return amount ;
        }
        
    }
    static double withdraw(double balance){
        double amount;

        System.out.print("what's the amont would you like to withdraw: ");
        amount = scanner.nextDouble();

        if (amount > balance){
            System.out.println("Insufficient Funds ");
            return 0;
        }
        else if(amount < 0){
            System.out.println("amount can't be negative");
            return 0;
        }
        else{
            return amount;
        }
    }
}
