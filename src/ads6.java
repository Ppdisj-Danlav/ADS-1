import java.util.Scanner;

public class ads6 {
    static long calls = 0;
    static long moves = 0;

    static void hanoi(int n, char from, char aux, char to) {
        calls++;
        if (n <= 0) return;
        hanoi(n - 1, from, to, aux);
        moves++;
        System.out.println("disk " + n + ": " + from + "->" + to);
        hanoi(n - 1, aux, from, to);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("n must be >= 0");
            scanner.close();
            return;
        }

        calls = 0;
        moves = 0;
        hanoi(n, 'A', 'B', 'C');
        System.out.println("Moves: " + moves);
        System.out.println("Calls: " + calls);
        scanner.close();
    }
}