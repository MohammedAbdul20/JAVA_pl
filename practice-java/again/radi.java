package again;
import java.util.Scanner;

public class radi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double radius;
        double circumference;
        double area;
        double volume;

        System.out.print("Enter the radius for your circle: ");
        radius = scanner.nextDouble();

        circumference = 2 * Math.PI * radius;

        area = Math.PI * Math.pow(radius, 2);

        volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);

        System.out.println("THE cirumcerference of the circle is: " + circumference+"cm");
        System.out.println("THE area of the circle is: " + area+"cm²");
        System.out.println("THE volume of the circle is: " + volume+"cm³");
        scanner.close();
    }
}
