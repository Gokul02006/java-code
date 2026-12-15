import java.util.Scanner;

public class Day09_ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        long temp = Math.abs((long)n);
        long reverse = 0;

        while (temp > 0) {
            reverse = reverse * 10 + temp % 10;
            temp /= 10;
        }

        if (n < 0) reverse = -reverse;

        System.out.println("Reverse: " + reverse);
        sc.close();
    }
}
