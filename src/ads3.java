import java.math.BigInteger;
import java.util.Scanner;

public class ads3 {
    static long linearCalls = 0;
    static long fastCalls = 0;

    static long powLinear(long a, long n, long m) {
        linearCalls++;
        if (m == 1) return 0;
        if (n == 0) return 1;

        BigInteger mod = BigInteger.valueOf(m);
        BigInteger base = BigInteger.valueOf(a).mod(mod);
        long rest = powLinear(a, n - 1, m);

        return base.multiply(BigInteger.valueOf(rest)).mod(mod).longValue();
    }

    static long powFast(long a, long n, long m) {
        fastCalls++;
        if (m == 1) return 0;
        if (n == 0) return 1;

        BigInteger mod = BigInteger.valueOf(m);
        long half = powFast(a, n / 2, m);
        BigInteger halfBi = BigInteger.valueOf(half);
        BigInteger res = halfBi.multiply(halfBi).mod(mod);

        if (n % 2 != 0) {
            BigInteger base = BigInteger.valueOf(a).mod(mod);
            res = res.multiply(base).mod(mod);
        }

        return res.longValue();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long a = scanner.nextLong();
        long n = scanner.nextLong();
        long m = scanner.nextLong();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid n or m");
            scanner.close();
            return;
        }

        fastCalls = 0;
        long fastResult = powFast(a, n, m);
        System.out.println("Fast: " + fastResult + " (Calls: " + fastCalls + ")");

        linearCalls = 0;
        long linearResult = powLinear(a, n, m);
        System.out.println("Linear: " + linearResult + " (Calls: " + linearCalls + ")");

        scanner.close();
    }
}
