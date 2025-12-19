import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class mortgage {
    public static void main(String[] args) {
        final byte months = 12;
        final short percentage = 100;

        int principle = 0;
        float monthlyRate = 0;
        int numberOfPayments = 0;

        System.out.println("welcome tO the Mortgage Calculator");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Principal ($1k - $1M): ");
            principle = scanner.nextInt();
            if ((principle >= 1000) && (principle <= 1_000_000) ){
                break;
            }
            System.out.println("Enter a number btw 1000 and 1000000");
        }

        while (true) {
            System.out.print("Enter the Anuual Interest rate: ");
            float annualRate = scanner.nextFloat();
            if (annualRate >=1 && annualRate <= 30){
                monthlyRate = annualRate/percentage/months;
                break;
            }
            System.out.println("Enter a number between 1 and 30 ");
        }
        
        while (true) {
            System.out.print("Enter the Period For the Loan: ");
            int period = scanner.nextInt();
            if (period >=1 && period<=30) {
                numberOfPayments = period*months;
                break;
            }
            System.out.println("Enter a value btw 1 and 30 ");
        }
        
        double Mortage = principle*(monthlyRate*Math.pow(1+monthlyRate,numberOfPayments))/(Math.pow(1+monthlyRate, numberOfPayments)-1);
        String mortageForamatted  = NumberFormat.getCurrencyInstance(Locale.US).format(Mortage);
        System.out.println(mortageForamatted);
    }
}