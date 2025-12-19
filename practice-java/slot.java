import java.util.Random;
import java.util.Scanner;

public class slot {
   public static void main(String[] args) {
      int balance = 100;
      int bet;
      int payOut;
      Scanner scanner = new Scanner(System.in);
      String[] row;
      String playAgain;

      System.out.println("***************************");
      System.out.println("Welcome to the slot machine");
      System.out.println("Symbols: ^ $ & # *");
      System.out.println("***************************");
      
      while(balance > 0){
         System.out.println("the current balnce is $"+ balance);
         System.out.print("Enter your bet Amount: ");
         bet = scanner.nextInt();
         scanner.nextLine();
         if (bet > balance){
            System.out.println("Sorry can't enter more than the balance");
            continue;
         }
         else if(bet <= 0){
            System.out.println("the bet should be greater than zero!");
         }
         else{
            balance-=bet;
         }
         System.out.println("Spinnning .......");
         row = stingRow();
         printRow(row);
         payOut = getPayout(row,bet);
         if(payOut > 0){
            System.out.println("you won wow (*^*)!!!! $"+ payOut);
            balance += payOut;
         }
         else{
            System.out.println("Sorry you lost this round (T-T) ");
         }
         System.out.print("Do you want to play Again(Y/N): ");
         playAgain = scanner.nextLine().toUpperCase();
         if(!playAgain.equals("Y")){
            break;
         }
      }
      System.out.println("your total balance is : "+ balance);
      System.out.println("Goodbye Come again");
      scanner.close();
      }
   static String[] stingRow(){

      String[] symbols = {"^","$","&","#","*"};
      String[] row = new String[3];
      Random random = new Random();

      for(int i =0; i < 3; i++){
         row[i] = symbols[random.nextInt(symbols.length)];
      }
      return row;
   }  
   static void printRow(String[] row){
      System.out.println("************");
      System.out.println(" "+ String.join(" | ",row));
      System.out.println("************");
   }
   static int getPayout(String[] row, int bet){
      if(row[0].equals(row[1]) && row[1].equals(row[2])){
         return switch(row[0]){
            case "^" -> bet * 3;
            case "$" -> bet * 4;
            case "&" -> bet * 5;
            case "#" -> bet * 10;
            case "*" -> bet * 20;
            default -> 0;
         };
      }
      else if(row[0].equals(row[1])){
         return switch(row[0]){
            case "^" -> bet * 2;
            case "$" -> bet * 3;
            case "&" -> bet * 4;
            case "#" -> bet * 5;
            case "*" -> bet * 10;
            default -> 0;
         };
      }
      else if(row[1].equals(row[2])){
         return switch(row[1]){
            case "^" -> bet * 2;
            case "$" -> bet * 3;
            case "&" -> bet * 4;
            case "#" -> bet * 5;
            case "*" -> bet * 10;
            default -> 0;
         };
      }
      return 0;

   }
}


