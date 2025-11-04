import java.util.Scanner;

public class tsd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalMarks = 0;

        System.out.println("Enter marks for 5 subjects (out of 100):");

        for (int i = 1; i <= 5; i++) {
            System.out.print("Subject " + i + ": ");
            int marks = sc.nextInt();
            totalMarks += marks;
        }

        double percentage = (totalMarks / 500.0) * 100;
        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
}
