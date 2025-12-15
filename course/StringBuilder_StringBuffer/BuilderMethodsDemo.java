public class BuilderMethodsDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");

        // 1. append() — добавляет в конец
        sb.append(" World");

        // 2. insert(int, String) — вставляет по индексу
        sb.insert(5, ",");

        // 3. delete(int, int) — удаляет диапазон [start, end)
        sb.delete(0, 1);

        // 4. deleteCharAt(int) — удаляет символ по индексу
        sb.deleteCharAt(0);

        // 5. replace(int, int, String) — заменяет диапазон
        sb.replace(0, 5, "Hi");

        // 6. reverse() — разворачивает строку
        sb.reverse();

        // 7. setCharAt(int, char) — заменяет символ по индексу
        sb.setCharAt(0, 'X');

        // 8. capacity() — текущая ёмкость буфера
        int cap = sb.capacity();

        // 9. length() — текущая длина содержимого
        int len = sb.length();

        // 10. charAt(int) — получение символа по индексу
        char c = sb.charAt(1);

        System.out.println(sb);
        System.out.println("Capacity: " + cap);
        System.out.println("Length: " + len);
        System.out.println("Char at 1: " + c);
    }
}