import java.util.StringJoiner;

public class StringJoinerExample {
    public static void main(String[] args) {
        // Простой StringJoiner с разделителем
        StringJoiner sj1 = new StringJoiner(", ");
        sj1.add("apple").add("banana").add("cherry");
        System.out.println(sj1); // apple, banana, cherry

        // StringJoiner с префиксом и суффиксом
        StringJoiner sj2 = new StringJoiner(" | ", "[", "]");
        sj2.add("x").add("y").add("z");
        System.out.println(sj2); // [x | y | z]
    }
}