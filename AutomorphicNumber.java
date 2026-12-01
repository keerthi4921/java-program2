
import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Not an Automorphic Number");
            return;
        }

        int square = num * num;
        int temp = num;
        int divisor = 1;

        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }

        if (square % divisor == num) {
            System.out.println("Automorphic Number");
        } else {
            System.out.println("Not an Automorphic Number");
        }
    }
}
