// Welcome message
import java.util.Scanner;
public class Assign1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.println("Hello " + name + ", you are " + age + " years old.");

        System.out.print("Welcome to the Java programming world, " + name + "!");
        
        scanner.close();
    }
}