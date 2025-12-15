public class InstanceOfGenerics {
    public static void main(String[] args) {
        Wrapper<String> strWrap = new Wrapper<>();
        Wrapper<Integer> intWrap = new Wrapper<>();

        // instanceof НЕ работает с конкретными generic-типами (из-за type erasure)
        // if (strWrap instanceof Wrapper<String>) { } // Ошибка компиляции

        // Работает только с необработанным типом (raw type)
        if (strWrap instanceof Wrapper) {
            System.out.println("strWrap is Wrapper");
        }

        // Или с ограниченным wildcard
        if (strWrap instanceof Wrapper<?>) {
            System.out.println("strWrap is Wrapper<?>");
        }
    }
}

class Wrapper<T> {
    private T item;
    public void setItem(T item) { this.item = item; }
    public T getItem() { return item; }
}