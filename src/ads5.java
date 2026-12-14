import java.util.Scanner;

public class ads5 {
    static long calls = 0;

    static void mystery(int n) {
        calls++;
        if (n <= 0) return;
        System.out.print(n + " ");
        mystery(n - 2);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        calls = 0;
        mystery(n);
        System.out.println();
        System.out.println("Calls: " + calls);
        scanner.close();
    }
}