import java.util.Scanner;

public class calc {
    public static void main(String[] args) {
        double number1;
        double number2;
        double result = 0;
        char operator;
        boolean validOperator = true;

        Scanner scanner = new Scanner(System.in);

        System.out.println("welcome to simple calculator!!!");
        
        System.out.print("Enter the number: ");
        number1 = scanner.nextDouble();

        System.out.print("What do you wnat to do with it (+,-,*,/,%,^ ): ");
        operator = scanner.next().charAt(0);

        System.out.print("Enter the second number: ");
        number2  = scanner.nextDouble();

        switch (operator) {
            case '+' -> result = number1 + number2; 
            case '-' -> result = number1 - number2;
            case '*' -> result = number1 * number2;
            case '/' -> {
                if (number2 == 0){
                    System.out.println("Can't divide by zero");
                    validOperator = false;
                }
                else
                    result = number1 / number2;
            }

            case '%' -> result = number1 % number2;
            case '^' -> result = Math.pow(number1, number2);
            default -> {
                System.out.println("invalid Operator");
                validOperator = false;
            }
        }
        if(validOperator){
            System.out.printf("%.2f",result);
        }
        
        scanner.close();
    }
}
