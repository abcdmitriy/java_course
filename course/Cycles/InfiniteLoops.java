public class InfiniteLoops {
    public static void main(String[] args) {
        int count = 0;

        // Бесконечный while с выходом
        while (true) {
            count++;
            if (count >= 3) break;
        }

        count = 0;

        // Бесконечный do-while с выходом
        do {
            count++;
            if (count >= 3) break;
        } while (true);
    }
}