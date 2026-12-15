
import java.util.Scanner;

public class Day02_EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        if (n % 2 == 0)
            System.out.println("Even Number");
        else
            System.out.println("Odd Number");

        sc.close();
    }
}
