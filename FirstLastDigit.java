
import java.util.Scanner;

public class FirstLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        num = Math.abs(num);

        int last = num % 10;
        int first = num;

        while (first >= 10) {
            first = first / 10;
        }

        System.out.println("First Digit: " + first);
        System.out.println("Last Digit: " + last);
    }
}
