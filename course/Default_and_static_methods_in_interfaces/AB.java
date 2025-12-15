interface A {
    default void greet() {
        System.out.println("Hello from A");
    }
}

interface B {
    default void greet() {
        System.out.println("Hello from B");
    }
}

// Ошибка компиляции: "inherits unrelated defaults for greet() from types A and B"
// class C implements A, B {}

// Решение: явно переопределить метод
class C implements A, B {
    @Override
    public void greet() {
        A.super.greet(); // вызов default-метода из A
        // или B.super.greet();
        // или собственная реализация
    }
}