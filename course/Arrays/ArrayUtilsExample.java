import java.util.Arrays;

public class ArrayUtilsExample {
    public static void main(String[] args) {
        int[] arr1 = {3, 1, 4, 1, 5};
        int[] arr2 = {3, 1, 4, 1, 5};
        int[] arr3 = {1, 3, 4, 5, 9};

        // toString
        System.out.println(Arrays.toString(arr1)); // [3, 1, 4, 1, 5]

        // sort
        int[] sorted = arr1.clone();
        Arrays.sort(sorted);
        System.out.println(Arrays.toString(sorted)); // [1, 1, 3, 4, 5]

        // binarySearch (требует отсортированный массив)
        int index = Arrays.binarySearch(sorted, 3);
        System.out.println(index); // 2

        // equals
        System.out.println(Arrays.equals(arr1, arr2)); // true
        System.out.println(Arrays.equals(arr1, arr3)); // false

        // compare (начиная с Java 9)
        System.out.println(Arrays.compare(arr1, arr2)); // 0
        System.out.println(Arrays.compare(arr1, arr3)); // отрицательное число
    }
}