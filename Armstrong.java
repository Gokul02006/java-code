
import java.util.Scanner;

public class Day07_Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int original = n;
        int temp = n;
        int digits = String.valueOf(n).length();
        int sum = 0;

        if (n < 0) {
            System.out.println("Invalid number");
        } else {
            while (temp > 0) {
                int digit = temp % 10;
                sum += (int)Math.pow(digit, digits);
                temp /= 10;
            }

            System.out.println(sum == original
                    ? "Armstrong Number" : "Not Armstrong Number");
        }

        sc.close();
    }
}
