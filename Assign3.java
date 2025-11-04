// Converts temperature from Fahrenheit to Celsius
import java.util.Scanner;

public class Assign3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in farenheit : ");
        double fahrenheit = sc.nextDouble();
        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.printf("Temperature in Celsius is : %.2f\n", celsius);
    }
    
}
