// P2erforms basic arithmetic operations
import java.util.Scanner;

public class Assign2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st no. : ");
        int num1 = input.nextInt();
        System.out.print("Enter 2nd no. : ");
        int num2 = input.nextInt();

        int sum = num1 + num2;
        System.out.println("\nSum of two numbers is : " + sum);
        
        int product = num1 * num2;
        System.out.println("\nProduct of two numbers is : " + product);

        int difference = num1 - num2;
        System.out.println("\nDifference of two numbers is : " + difference);

        int quotient = num1 / num2;
        System.out.println("\nQuotient of two numbers is : " + quotient);
    }
}
