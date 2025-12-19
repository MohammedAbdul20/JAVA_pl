import java.text.NumberFormat;

public class dat {
    public static void main(String[] args) {
        NumberFormat currency= NumberFormat.getCurrencyInstance();
        String result=currency.format(1234567.89);
        System.out.println(result);
    }
}

