public class VarArgsOverload {
    public void display(int... values) {
        System.out.println("int... called, count: " + values.length);
    }

    public void display(String... values) {
        System.out.println("String... called, count: " + values.length);
    }

    public void display(int a, int... values) {
        System.out.println("int + int... called, first: " + a + ", rest: " + values.length);
    }

    public void display(Object... values) {
        System.out.println("Object... called, count: " + values.length);
    }
}