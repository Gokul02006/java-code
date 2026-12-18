import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        long x = Math.abs((long)a);
        long y = Math.abs((long)b);
        long gcd = 0;

        long p = x, q = y;

        while (q != 0) {
            long temp = q;
            q = p % q;
            p = temp;
        }

        gcd = p;
        long lcm = (x == 0 || y == 0) ? 0 : (x / gcd) * y;

        System.out.println("LCM: " + lcm);

        sc.close();
    }
}
