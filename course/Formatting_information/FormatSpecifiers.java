public class FormatSpecifiers {
    public static void main(String[] args) {
        boolean flag = true;
        char ch = 'A';
        int num = 42;
        double value = 3.14159;
        String text = "Hello";

        System.out.printf("Boolean: %b%n", flag);
        System.out.printf("Char: %c%n", ch);
        System.out.printf("Integer: %d%n", num);
        System.out.printf("Float: %.2f%n", value);
        System.out.printf("String: %s%n", text);
    }
}