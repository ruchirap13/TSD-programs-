// Simple Interest Calculation
import java.util.Scanner;

public class Assign4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principal: ");
        double principal = input.nextDouble();
        System.out.print("Enter rate of interest: ");
        double rate = input.nextDouble();
        System.out.print("Enter time in years: ");
        double time = input.nextDouble();
        double interest = (principal * rate * time) / 100;
        System.out.printf("Simple Interest is: %.2f\n", interest);
    }
    
}
