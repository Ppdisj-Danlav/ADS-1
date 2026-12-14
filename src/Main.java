import java.util.Scanner;

public class Main {
    private static long callCount = 0;

    public static long sumOfDigits(long n, int base) {
        callCount++;

        if (n < 0) {
            return sumOfDigits(-n, base);
        }
        if (n == 0) {
            return 0;
        }
        return (n % base) + sumOfDigits(n / base, base);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLong() || !scanner.hasNextInt()) {
            System.out.println("Invalid input");
            scanner.close();
            return;
        }

        long n = scanner.nextLong();
        int base = scanner.nextInt();

        if (base < 2) {
            System.out.println("Base must be >= 2");
            scanner.close();
            return;
        }

        callCount = 0;
        long result = sumOfDigits(n, base);

        System.out.println(result);
        System.out.println("Calls: " + callCount);

        scanner.close();
    }
}