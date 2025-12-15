public class OperatorsDemo {
    public static void main(String[] args) {
        int a = 10;
        a += 5;
        a -= 2;
        a *= 3;
        a /= 4;
        a %= 2;

        String s = "Hello";
        s += " World";

        int x = (a > 0) ? 1 : -1;

        boolean flag1 = true || false;
        boolean flag2 = true && false;

        int b1 = 5 | 3;
        int b2 = 5 ^ 3;
        int b3 = 5 & 3;

        boolean eq = (a == x);
        boolean neq = (a != x);
        boolean lt = (a < x);
        boolean le = (a <= x);
        boolean gt = (a > x);
        boolean ge = (a >= x);

        int sh1 = 8 << 1;
        int sh2 = 8 >> 1;
        int sh3 = -8 >>> 1;

        int sum = 10 + 5;
        int diff = 10 - 5;
        String concat = "a" + "b";

        int prod = 6 * 7;
        int quot = 15 / 3;
        int rem = 15 % 4;

        int i = 5;
        int postInc = i++;
        int preInc = ++i;
        int postDec = i--;
        int preDec = --i;

        int bitwiseNot = ~5;
        boolean logicalNot = !true;

        int grouped = (2 + 3) * 4;
        int[] arr = {1, 2, 3};
        int fromArr = arr[1];
    }
}