import java.util.Scanner;

public class Task1QuickSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        quickSort(array, 0, n - 1);

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(array[i]);
        }
        System.out.println();
    }

    // сортирует кусок массива от left до right включительно
    static void quickSort(int[] array, int left, int right) {
        if (left >= right) {
            return; // один элемент или пустой кусок - делать нечего
        }

        // опорный элемент - середина текущего диапазона
        int pivot = array[left + (right - left) / 2];

        int i = left;
        int j = right;
        while (i <= j) {
            // сдвигаем указатели к элементам, которые стоят не на своей стороне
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

        // теперь слева от j все маленькие, справа от i все большие
        quickSort(array, left, j);
        quickSort(array, i, right);
    }
}
