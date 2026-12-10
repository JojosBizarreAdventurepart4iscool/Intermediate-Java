import java.util.Arrays;
import java.util.Random;

@SuppressWarnings({ "unchecked, unused, ManualArrayCopy" })
public class sortingalgorithms {
    public static <T extends Comparable<T>> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static <T extends Comparable<T>> void bubbleSort(T[] arr) {
        for (int x = 0; x < arr.length - 1; x++) {
            for (int y = 0; y < arr.length - x - 1; y++) {
                if (arr[y].compareTo(arr[y + 1]) > 0) {
                    swap(arr, y, y + 1);
                }
            }

        }
    }

    public static <T extends Comparable<T>> void insertionSort(T[] arr) {
        insertionSort(arr, arr.length);
    }

    public static <T extends Comparable<T>> void insertionSort(T[] arr, int n) {
        for (int x = 1; x < n; x++) {
            T key = arr[x];
            int y = x - 1;
            while (y >= 0 && arr[y].compareTo(key) > 0) {
                arr[y + 1] = arr[y];
                y--;
            }
            arr[y + 1] = key;

        }
    }

    public static <T extends Comparable<T>> void selectionSort(T arr[]) {
        for (int x = 0; x < arr.length; x++) {
            int minIndex = x;
            for (int j = x + 1; j < arr.length; j++) {
                if (arr[j].compareTo(arr[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            T temp = arr[x];
            arr[x] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static <T extends Comparable<T>> void shellSort(T arr[]) {
        int gap = arr.length / 2;
        while (gap > 0) {
            for (int x = gap; x < arr.length; x++) {
                T t = arr[x];
                int j = x;
                while (j >= gap && arr[j - gap].compareTo(t) > 0) {
                    arr[j] = arr[j - gap];
                    j = j - gap;
                }
                arr[j] = t;
            }
            gap = gap - 2;
        }
    }

    public static <T extends Comparable<T>> void mergeSort(T[] arr) {
        if (arr.length > 1) {
            int middle = arr.length / 2;
            T[] L = Arrays.copyOfRange(arr, 0, middle);
            T[] R = Arrays.copyOfRange(arr, middle, arr.length);
            mergeSort(L);
            mergeSort(R);
            merge(arr, L, R);
        }
    }

    public static <T extends Comparable<T>> void merge(T[] arr, T[] l, T[] r) {
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < l.length && j < r.length) {
            if (l[i].compareTo(r[j]) < 0) {
                arr[k] = l[i];
                i = i + 1;
            } else {
                arr[k] = r[j];
                j = j + 1;
            }
            k = k + 1;
        }
        while (i < l.length) {
            arr[k] = l[i];
            i = i + 1;
            k = k + 1;
        }
        while (j < r.length) {
            arr[k] = r[j];
            j = j + 1;
            k = k + 1;
        }
    }

    public static <T extends Comparable<T>> void quickSort(T[] arr) {
        quickSort(arr, 0, arr.length - 1);

    }

    public static <T extends Comparable<T>> void quickSort(T[] arr, int low, int high) {
        if (low < high) {
            int pivot = partition(arr, low, high);
            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);
        }
    }

    public static <T extends Comparable<T>> int partition(T[] arr, int low, int high) {
        // generate pivoit - random element;
        int pivoitIndex = low + (int) (Math.random() * (high - low + 1));
        T pivot = arr[pivoitIndex];
        int partitionIndex = low - 1;

        for (int k = low; k <= high; k++) {
            if (arr[k].compareTo(pivot) <= 0) {
                partitionIndex++;
            }
        }
        swap(arr, pivoitIndex, partitionIndex);

        int i = low, j = high;

        while (i < j) {
            if (arr[i].compareTo(pivot) <= 0) {
                i++;
            } else if (arr[j].compareTo(pivot) > 0) {
                j--;
            } else {
                swap(arr, i, j);
                i++;
                j--;
            }
        }
        return partitionIndex;
    }

}
