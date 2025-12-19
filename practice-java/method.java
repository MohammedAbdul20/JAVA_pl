import java.util.Scanner;

public class method {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(cube(3));
        String result = getFullName("Habib", "Mohammed");
        System.out.println(result);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        response(name);

    }
    static double cube(double number){
        return number * number * number ;
    }
    static String getFullName(String first, String last){
        return first +" "+ last;
    }
    static void response(String name){
        System.out.printf("Hello my guy %s",name);
    }
}
