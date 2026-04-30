import java.util.*;

public class Main {

    // Task 1
    public static void task1() {
        String s1 = "listen";
        String s2 = "silent";

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    // Task 2
    public static void task2() {
        int[] arr = {7, 2, 9, 4, 1, 5};
        int k = 3;

        Arrays.sort(arr);

        System.out.println(arr[k - 1]);
    }

    // Task 3
    public static void task3() {
        int[] arr = {2, 2, 1, 2, 3, 2, 2};

        Arrays.sort(arr);

        int median = arr[arr.length / 2];

        System.out.println(median);
    }

    // Task 4
    public static void task4() {
        int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days = 5;

        int result = shipWithinDays(weights, days);

        System.out.println(result);
    }

    public static int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;

        for (int w : weights) {
            left = Math.max(left, w);
            right += w;
        }

        while (left < right) {
            int mid = (left + right) / 2;

            if (canShip(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public static boolean canShip(int[] weights, int days, int capacity) {
        int usedDays = 1;
        int currentWeight = 0;

        for (int w : weights) {
            if (currentWeight + w > capacity) {
                usedDays++;
                currentWeight = 0;
            }

            currentWeight += w;
        }

        return usedDays <= days;
    }

    public static void main(String[] args) {
        System.out.println("Task 1:");
        task1();

        System.out.println("\nTask 2:");
        task2();

        System.out.println("\nTask 3:");
        task3();

        System.out.println("\nTask 4:");
        task4();
    }
}
