public class BooleanCreation {
    public static void main(String[] args) {
        // Через valueOf с boolean
        Boolean b1 = Boolean.valueOf(true);
        Boolean b2 = Boolean.valueOf(false);

        // Через valueOf с String
        Boolean b3 = Boolean.valueOf("true");
        Boolean b4 = Boolean.valueOf("TRUE");
        Boolean b5 = Boolean.valueOf("false");
        Boolean b6 = Boolean.valueOf("anyOtherString"); // false

        // Через конструктор — НЕ РЕКОМЕНДУЕТСЯ, но технически возможно (deprecated в новых версиях)
        // Boolean b7 = new Boolean(true); // избегать

        // Автоупаковка
        Boolean b8 = true;
        Boolean b9 = false;
    }
}