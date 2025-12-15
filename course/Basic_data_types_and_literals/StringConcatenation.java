public class StringConcatenation {
    public static void main(String[] args) {
        String text = "Результат: ";

        System.out.println(text + 42);
        System.out.println(text + 3.14);
        System.out.println(text + true);
        System.out.println(text + 'X');

        Integer num = 100;
        System.out.println(text + num);

        System.out.println("a" + 1 + 2);
        System.out.println(1 + 2 + "a");
    }
}