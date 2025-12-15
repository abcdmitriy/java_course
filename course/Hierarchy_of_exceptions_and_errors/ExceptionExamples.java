public class ExceptionExamples {
    public static void main(String[] args) {
        try {
            // ArithmeticException
            int a = 5 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль");
        }

        try {
            // ArrayIndexOutOfBoundsException
            int[] arr = new int[3];
            arr[10] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Выход за границы массива");
        }

        try {
            // IllegalArgumentException
            throw new IllegalArgumentException("Неверный аргумент");
        } catch (IllegalArgumentException e) {
            System.out.println("Недопустимый аргумент");
        }

        try {
            // ClassCastException
            Object obj = "text";
            Integer num = (Integer) obj;
        } catch (ClassCastException e) {
            System.out.println("Неверное приведение типов");
        }

        try {
            // NullPointerException
            String s = null;
            int len = s.length();
        } catch (NullPointerException e) {
            System.out.println("Обращение к null");
        }
    }
}