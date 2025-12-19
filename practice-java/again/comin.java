package again;

import java.util.Scanner;

public class comin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter the amount: ");
        principal = scanner.nextInt();

        System.out.print("Enter the interest rate: ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Enter the # of times it is compounded in a year: ");
        timesCompounded = scanner.nextInt();

        System.out.print("Enter the no of years: ");
        years = scanner.nextInt();

        amount = principal * Math.pow(1+ rate/timesCompounded, timesCompounded*years);

        System.out.println("The amount after "+ years + " is "+ amount);

        System.out.printf("The amount after %d year/s is %.2f", years,amount);
    }
} 
