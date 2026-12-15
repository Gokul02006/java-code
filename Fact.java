
import java.util.Scanner;

public class Day04_Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        long fact = 1;

        if (n < 0 || n > 20) {
            System.out.println("Invalid input");
        } else {
            for (int i = 1; i <= n; i++) {
                fact *= i;
            }
            System.out.println("Factorial: " + fact);
        }

        sc.close();
    }
}
