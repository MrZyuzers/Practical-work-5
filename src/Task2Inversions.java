import java.util.Scanner;

public class Task2Inversions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        long inversions = mergeSort(array, 0, n - 1);
        System.out.println(inversions);
    }

    // сортирует array[left..right] и возвращает число инверсий внутри этого куска
    static long mergeSort(int[] array, int left, int right) {
        if (left >= right) {
            return 0; // один элемент - инверсий нет
        }

        int mid = (left + right) / 2;
        long inversions = mergeSort(array, left, mid);
        inversions += mergeSort(array, mid + 1, right);
        inversions += merge(array, left, mid, right);
        return inversions;
    }

    // слияние двух отсортированных половин, заодно считаем инверсии
    static long merge(int[] array, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;    // где сейчас стоим в левой половине
        int j = mid + 1; // где стоим в правой половине
        int k = 0;       // куда писать во временном массиве
        long inversions = 0;

        // идем по двум половинам и берем меньший элемент
        while (i <= mid && j <= right) {
            if (array[i] <= array[j]) {
                // равные берем слева, чтобы не считать их инверсией
                temp[k] = array[i];
                i++;
            } else {
                // array[j] меньше array[i], значит он меньше всего остатка левой половины
                inversions += mid - i + 1;
                temp[k] = array[j];
                j++;
            }
            k++;
        }

        // докидываем остаток, одна из половин уже пустая
        while (i <= mid) {
            temp[k] = array[i];
            i++;
            k++;
        }
        while (j <= right) {
            temp[k] = array[j];
            j++;
            k++;
        }

        // переписываем отсортированный кусок обратно
        for (int t = 0; t < temp.length; t++) {
            array[left + t] = temp[t];
        }

        return inversions;
    }
}
