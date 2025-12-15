public class StringMethodsDemo {
    public static void main(String[] args) {
        String s = "  Hello World!  ";

        // 1. trim() — удаляет пробелы по краям
        String t1 = s.trim();

        // 2. length() — длина строки
        int len = t1.length();

        // 3. charAt(int) — символ по индексу
        char c = t1.charAt(0);

        // 4. substring(int, int) — подстрока
        String sub = t1.substring(0, 5);

        // 5. toLowerCase() — в нижний регистр
        String low = t1.toLowerCase();

        // 6. toUpperCase() — в верхний регистр
        String up = t1.toUpperCase();

        // 7. replace(char, char) — замена символов
        String rep = t1.replace(' ', '_');

        // 8. startsWith(String) — начинается ли с...
        boolean starts = t1.startsWith("Hello");

        // 9. endsWith(String) — заканчивается ли на...
        boolean ends = t1.endsWith("!");

        // 10. equalsIgnoreCase() — сравнение без учёта регистра
        boolean eq = t1.equalsIgnoreCase("HELLO WORLD!");

        System.out.println(t1);
        System.out.println(len);
        System.out.println(c);
        System.out.println(sub);
        System.out.println(low);
        System.out.println(up);
        System.out.println(rep);
        System.out.println(starts);
        System.out.println(ends);
        System.out.println(eq);
    }
}