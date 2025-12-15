public class MultiCatchExamples {
    public static void main(String[] args) {
        // Несколько исключений обрабатываются одинаково
        try {
            int[] arr = {};
            int x = 10 / 0;
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Обработка одинаково: " + e.getClass().getSimpleName());
        }

        // Иерархия исключений: обрабатываем от более конкретного к общему
        try {
            throw new IllegalArgumentException("test");
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено IllegalArgumentException");
        } catch (RuntimeException e) {
            System.out.println("Перехвачено RuntimeException");
        } catch (Exception e) {
            System.out.println("Перехвачено Exception");
        }
    }
}