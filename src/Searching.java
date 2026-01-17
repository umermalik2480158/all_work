class SearchingBase {
    int search(int[] numbers, int key) {
        return -1;
    }
}

class LinearSearch extends SearchingBase {
    int search(int[] numbers, int key) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == key)
                return i;
        }
        return -1;
    }
}

class BinarySearchIterative extends SearchingBase {
    int search(int[] numbers, int key) {
        int start = 0, end = numbers.length - 1;

        while (start <= end) {
            int middle = (start + end) / 2;

            if (numbers[middle] == key)
                return middle;
            else if (key > numbers[middle])
                start = middle + 1;
            else
                end = middle - 1;
        }
        return -1;
    }
}

public class Searching {
    public static void main(String[] args) {

        int[] numbers = {3,6,8,9,12,15,18};

        SearchingBase linearSearch = new LinearSearch();
        System.out.println(linearSearch.search(numbers, 8));

        SearchingBase binarySearch = new BinarySearchIterative();
        System.out.println(binarySearch.search(numbers, 15));
    }
}
