// remove duplicate characters from a string
import java.util.LinkedHashSet;
import java.util.Scanner;

public class Assign20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        LinkedHashSet<Character> charSet = new LinkedHashSet<>();
        for (char ch : str.toCharArray()) {
            charSet.add(ch);
        }
        StringBuilder result = new StringBuilder();
        for (char ch : charSet) {
            result.append(ch);
        }
        System.out.println("String after removing duplicates: " + result.toString());
        sc.close();
    }
    
}
