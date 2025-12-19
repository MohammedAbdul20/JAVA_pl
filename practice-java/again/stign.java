package again;

import java.util.Scanner;

public class stign {
    public static void main(String[] args) {
        String word;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the string: ");
        word = scanner.nextLine();

        

        if (word.isEmpty() || word.equals("nigga")){
            System.out.println("kill yourself");
        }
        else{
            System.out.printf("The string all capitalized %s \n",word.toUpperCase());

            System.out.printf("The string length %s \n",word.length());

            System.out.printf("The character at a certain index is, here index 0 %s,\n" ,word.charAt(0));

            System.out.printf("The index  of a certian character is %s, here char a\n" ,word.indexOf("a"));
        
            System.out.println("There's also replace which help in replaces a certain character with a different one and many others futher study is required.");
        }
    }
}
