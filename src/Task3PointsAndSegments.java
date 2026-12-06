import java.util.Scanner;

public class Task3PointsAndSegments {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = scanner.nextInt();
            ends[i] = scanner.nextInt();
        }

        // сортируем начала и концы той же быстрой сортировкой
        quickSort(starts, 0, n - 1);
        quickSort(ends, 0, n - 1);

        for (int i = 0; i < m; i++) {
            int point = scanner.nextInt();

            // сколько отрезков уже начались к точке (начало <= point)
            int started = countNotGreater(starts, point);
            // сколько уже закончились до точки (конец < point)
            int finished = countLess(ends, point);

            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(started - finished);
        }
        System.out.println();
    }

    // сколько элементов массива не больше x (бинарный поиск)
    static int countNotGreater(int[] array, int x) {
        int left = 0;
        int right = array.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (array[mid] <= x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    // сколько элементов массива строго меньше x
    static int countLess(int[] array, int x) {
        int left = 0;
        int right = array.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (array[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    // быстрая сортировка из первой задачи
    static void quickSort(int[] array, int left, int right) {
        if (left >= right) {
            return;
        }

        int pivot = array[left + (right - left) / 2];

        int i = left;
        int j = right;
        while (i <= j) {
            while (array[i] < pivot) {
                i++;
            }
            while (array[j] > pivot) {
                j--;
            }
            if (i <= j) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
                j--;
            }
        }

        quickSort(array, left, j);
        quickSort(array, i, right);
    }
}
