class SearchingRecursionBase {
    int search(int[] numbers, int key) {
        return -1;
    }
}

class LinearSearchRecursive extends SearchingRecursionBase {
    int search(int[] numbers, int key) {
        return helper(numbers, key, 0);
    }

    int helper(int[] numbers, int key, int position) {
        if (position == numbers.length)
            return -1;
        if (numbers[position] == key)
            return position;
        return helper(numbers, key, position + 1);
    }
}

class BinarySearchRecursive extends SearchingRecursionBase {
    int search(int[] numbers, int key) {
        return helper(numbers, 0, numbers.length - 1, key);
    }

    int helper(int[] numbers, int start, int end, int key) {
        if (start > end)
            return -1;

        int middle = (start + end) / 2;

        if (numbers[middle] == key)
            return middle;

        if (key < numbers[middle])
            return helper(numbers, start, middle - 1, key);

        return helper(numbers, middle + 1, end, key);
    }
}

public class Searchingrecursive {
    public static void main(String[] args) {

        int[] numbers = {3,6,9,12,87,99,100,120};

        SearchingRecursionBase linearSearch = new LinearSearchRecursive();
        System.out.println(linearSearch.search(numbers, 12));

        SearchingRecursionBase binarySearch = new BinarySearchRecursive();
        System.out.println(binarySearch.search(numbers, 120));
    }
}
