import java.util.*;

public class WildcardExample {
    public static void main(String[] args) {
        List<Integer> ints = Arrays.asList(1, 2, 3);
        List<Double> doubles = Arrays.asList(1.1, 2.2, 3.3);
        List<Number> numbers = new ArrayList<>();


        printNumbers(ints);
        printNumbers(doubles);

        addIntegers(numbers);

    }

    public static void printNumbers(List<? extends Number> list) {
        for (Number n : list) {
            System.out.println(n);
        }
    }

    public static void addIntegers(List<? super Integer> list) {
        list.add(42);
    }
}