import java.util.Scanner;

public class CGPACalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks for 3 subjects (out of 100):");

        int marks1 = sc.nextInt();
        int marks2 = sc.nextInt();
        int marks3 = sc.nextInt();

        int totalMarks = marks1 + marks2 + marks3;
        int maxMarks = 300; // 3 subjects * 100 marks each

        double cgpa = (totalMarks / (double) maxMarks) * 10;

        System.out.printf("Your CGPA is: %.2f\n", cgpa);

        sc.close();
    }
}
