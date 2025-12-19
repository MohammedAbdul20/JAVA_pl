import java.util.Scanner;

public class bool {
    public static void main(String[] args) {
       String input = "";
       Scanner scanner = new Scanner(System.in);
       while(true){
        System.out.print("Input: ");
        input = scanner.next().toLowerCase();
        if(input.equals("fail"))
          continue;
        if(input.equals("quit"))
          break;//if using while (true) always have have a brake statement or memory consumption goes through roof.
        System.out.println(input);
       }
       }
       } 

