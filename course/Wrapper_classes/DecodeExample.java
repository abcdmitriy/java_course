public class DecodeExample {
    public static void main(String[] args) {
        // десятичное
        Integer dec = Integer.decode("123");
        // восьмеричное (с 0)
        Integer oct = Integer.decode("0123");
        // шестнадцатеричное (с 0x или 0X)
        Integer hex1 = Integer.decode("0x7B");
        Integer hex2 = Integer.decode("0X7B");
        // со знаком
        Integer neg = Integer.decode("-123");

        System.out.println(dec); // 123
        System.out.println(oct); // 83
        System.out.println(hex1); // 123
        System.out.println(neg);  // -123

        // Аналогично для других wrapper-классов
        Long longVal = Long.decode("0x10");
        Byte byteVal = Byte.decode("077");
        Short shortVal = Short.decode("0x1F");
    }
}