import java.util.Scanner;

public class ads {
    static long calls = 0;

    static int findMax(int[] arr, int idx) {
        calls++;
        if (idx == arr.length - 1) {
            return arr[idx];
        }
        int restMax = findMax(arr, idx + 1);
        return Math.max(arr[idx], restMax);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive");
            scanner.close();
            return;
        }

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        calls = 0;
        int maxVal = findMax(arr, 0);
        System.out.println(maxVal);
        System.out.println("Calls: " + calls);
        scanner.close();
    }
}