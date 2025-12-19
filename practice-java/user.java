import java.util.Scanner;
public class user {
    public static void main(String[] args) {
     
        String username;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the username please: ");
        username = scanner.nextLine();
        
        if (username.length() < 4 || username.length() > 12){
            System.out.println("the username shoul be btw 4-12 characters");
        }
        else if(username.contains(" ")  || (username.contains("_"))) {
            System.out.println("Your username must not contain space and underscore");
        }
        else{
            System.out.println("welcome " + username);
        }
    }
}
