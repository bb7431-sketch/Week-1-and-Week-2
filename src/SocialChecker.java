import java.util.Scanner;

public class SocialChecker {

    // Function to find sum of proper divisors
    public static int sumOfDivisors(int n) {
        int sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int sumA = sumOfDivisors(a);
        int sumB = sumOfDivisors(b);

        if (sumA == b && sumB == a) {
            System.out.println("The numbers are SOCIAL (Amicable) numbers.");
        } else {
            System.out.println("The numbers are NOT social numbers.");
        }

        sc.close();
    }
}
