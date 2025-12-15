public class MixedArithmetic {
    public static void main(String[] args) {
        int    a = 10;
        double b = 3.5;
        long   c = 100L;
        short  d = 5;

        // int + double → double
        System.out.println(a + b); // → 13.5 (тип double)

        // int + long → long
        System.out.println(a + c); // → 110 (тип long)

        // short + int → int (short расширяется до int)
        System.out.println(d + a); // → 15 (тип int)

        // byte + byte → int! (все целые < int → int при операциях)
        byte x = 10, y = 20;
        // byte z = x + y; // ← Ошибка! Нужно приведение: (byte)(x + y)
        int z = x + y; // → 30 (int)
    }
}