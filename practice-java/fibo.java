import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = 0;
        int b = 1;
        System.out.print("how many element do you want: ");
        int range =  scanner.nextInt();

        for (int i =0 ; i < range ; i ++){
            System.out.print(a + " ");
            int next = a+b;
            a = b;
            b = next;

        }
    }
}
