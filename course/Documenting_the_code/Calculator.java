/**
 * Утилитный класс для выполнения базовых арифметических операций.
 * <p>
 * Поддерживает сложение и деление целых чисел.
 * </p>
 *
 * @author Дмитрий
 * @version 1.0
 */
public class Calculator {

    /**
     * Складывает два целых числа.
     *
     * @param a первое слагаемое
     * @param b второе слагаемое
     * @return сумма {@code a + b}
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Делит одно целое число на другое.
     *
     * @param dividend делимое
     * @param divisor делитель
     * @return результат целочисленного деления {@code dividend / divisor}
     * @throws IllegalArgumentException если {@code divisor} равен нулю
     */
    public static int divide(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("Делитель не может быть нулём");
        }
        return dividend / divisor;
    }
}