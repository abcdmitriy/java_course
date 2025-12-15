public class NarrowingExample {
    public static void main(String[] args) {
        // double → int
        double d = 123.456;
        int i = (int) d;
        System.out.println(i);

        // long → byte
        long big = 300L;
        byte b = (byte) big;
        System.out.println(b);

        // int → char
        int code = 65;
        char ch = (char) code;
        System.out.println(ch);

        // int → short
        int n = 10000;
        short s = (short) n;
        System.out.println(s);

        // сли выйти за пределы:
        int m = 100000;
        short t = (short) m;
        System.out.println(t);
    }
}