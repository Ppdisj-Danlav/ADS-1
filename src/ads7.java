import java.util.Scanner;

public class ads7 {
    static long calls = 0;

    static void generateBalanced(int n, int open, int close, String current) {
        calls++;
        if (current.length() == 2 * n) {
            System.out.print(current + " ");
            return;
        }
        if (open < n) {
            generateBalanced(n, open + 1, close, current + "(");
        }
        if (close < open) {
            generateBalanced(n, open, close + 1, current + ")");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("n must be >= 0");
            scanner.close();
            return;
        }

        calls = 0;
        generateBalanced(n, 0, 0, "");
        System.out.println();
        System.out.println("Calls: " + calls);
        scanner.close();
    }
}