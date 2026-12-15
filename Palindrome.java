
import java.util.Scanner;

public class Day06_Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int original = n;
        int reverse = 0;

        while (n > 0) {
            reverse = reverse * 10 + n % 10;
            n /= 10;
        }

        System.out.println(original >= 0 && original == reverse
                ? "Palindrome" : "Not Palindrome");

        sc.close();
    }
}
