package again;
import java.util.Scanner;;

public class item {
    public static void main(String[] args){
        System.out.println("Welcome to checkout!");

        Scanner scanner = new Scanner(System.in);

        String item;
        int quantity;
        double price;
        double total;
        char currency = '$';

        System.out.print("Enter your item name: ");
        item = scanner.nextLine();
        System.out.print("Enter your item price: ");
        price = scanner.nextDouble();
        System.out.print("Enter your item Quantity: ");
        quantity = scanner.nextInt();
        total = price * quantity;
        System.out.println("You have bought " + quantity + " " + item+"/s");
        System.out.println("your total is " +currency+total);
        scanner.close();
    }
}
