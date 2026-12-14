import java.util.Scanner;

public class ads4 {
    static long calls = 0;

    static long sequenceG(int n, long p, long q) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return sequenceG(n - 1, p, q) + sequenceG(n - 2, p, q);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long p = scanner.nextLong();
        long q = scanner.nextLong();
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("n must be >= 0");
            scanner.close();
            return;
        }

        calls = 0;
        long result = sequenceG(n, p, q);
        System.out.println(result);
        System.out.println("Calls: " + calls);
        scanner.close();
    }
}