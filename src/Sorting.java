import java.util.Arrays;

abstract class SortingBase {
    abstract void sort(int[] numbers);

    void print(int[] numbers) {
        System.out.println(Arrays.toString(numbers));
    }
}

class BubbleSort extends SortingBase {
    void sort(int[] numbers) {
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - i - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
    }
}

class SelectionSort extends SortingBase {
    void sort(int[] numbers) {
        for (int i = 0; i < numbers.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] < numbers[minIndex])
                    minIndex = j;
            }
            int temp = numbers[i];
            numbers[i] = numbers[minIndex];
            numbers[minIndex] = temp;
        }
    }
}

class InsertionSort extends SortingBase {
    void sort(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            int currentValue = numbers[i];
            int j = i - 1;
            while (j >= 0 && numbers[j] > currentValue) {
                numbers[j + 1] = numbers[j];
                j--;
            }
            numbers[j + 1] = currentValue;
        }
    }
}

class MergeSort extends SortingBase {
    void sort(int[] numbers) {
        divide(numbers, 0, numbers.length - 1);
    }

    void divide(int[] numbers, int start, int end) {
        if (start >= end)
            return;
        int middle = start + (end - start) / 2;
        divide(numbers, start, middle);
        divide(numbers, middle + 1, end);
        conquer(numbers, start, middle, end);
    }

    void conquer(int[] numbers, int start, int middle, int end) {
        int[] tempArray = new int[end - start + 1];
        int i = start, j = middle + 1, k = 0;

        while (i <= middle && j <= end) {
            if (numbers[i] <= numbers[j])
                tempArray[k++] = numbers[i++];
            else
                tempArray[k++] = numbers[j++];
        }

        while (i <= middle)
            tempArray[k++] = numbers[i++];

        while (j <= end)
            tempArray[k++] = numbers[j++];

        for (int x = 0, y = start; x < tempArray.length; x++, y++)
            numbers[y] = tempArray[x];
    }
}

class QuickSort extends SortingBase {
    void sort(int[] numbers) {
        quick(numbers, 0, numbers.length - 1);
    }

    void quick(int[] numbers, int left, int right) {
        if (left < right) {
            int pivotIndex = partition(numbers, left, right);
            quick(numbers, left, pivotIndex - 1);
            quick(numbers, pivotIndex + 1, right);
        }
    }

    int partition(int[] numbers, int left, int right) {
        int pivot = numbers[right];
        int i = left - 1;

        for (int j = left; j < right; j++) {
            if (numbers[j] < pivot) {
                i++;
                swap(numbers, i, j);
            }
        }
        swap(numbers, i + 1, right);
        return i + 1;
    }

    void swap(int[] numbers, int i, int j) {
        int temp = numbers[i];
        numbers[i] = numbers[j];
        numbers[j] = temp;
    }
}

public class Sorting {
    public static void main(String[] args) {

        int[] array1 = {6, 2, 4, 5};
        int[] array2 = array1.clone();
        int[] array3 = array1.clone();
        int[] array4 = array1.clone();
        int[] array5 = array1.clone();

        SortingBase sorter1 = new BubbleSort();
        sorter1.sort(array1);
        sorter1.print(array1);

        SortingBase sorter2 = new SelectionSort();
        sorter2.sort(array2);
        sorter2.print(array2);

        SortingBase sorter3 = new InsertionSort();
        sorter3.sort(array3);
        sorter3.print(array3);

        SortingBase sorter4 = new MergeSort();
        sorter4.sort(array4);
        sorter4.print(array4);

        SortingBase sorter5 = new QuickSort();
        sorter5.sort(array5);
        sorter5.print(array5);
    }
}
