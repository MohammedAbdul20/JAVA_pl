import java.util.Scanner;

public class arr {
    public static void main(String[] args) {
        String[] fruits ;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int size = scanner.nextInt();
        scanner.nextLine();
        
        fruits = new String[size];

        for (int i = 0 ; i < fruits.length;i++){
            System.out.print("Enter the fruits: ");
            fruits[i] = scanner.nextLine();
        }
        
        for(String fruit: fruits){
            System.out.println(fruit);
        }
    }
}
