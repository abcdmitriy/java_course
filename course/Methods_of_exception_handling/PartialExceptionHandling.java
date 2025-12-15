public class PartialExceptionHandling {
    public static void main(String[] args) {
        try {
            // Исключение, которое будет перехвачено
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Перехвачено: деление на ноль");
        }

        // Исключение, которое НЕ будет перехвачено — приведёт к аварийной остановке
        int[] arr = null;
        arr[0] = 1; // NullPointerException — не в try-catch
    }
}