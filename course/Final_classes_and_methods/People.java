class Parent {
    public final void finalMethod() {
        System.out.println("Этот метод нельзя переопределить");
    }
}

class Child extends Parent {
    // Ошибка компиляции: "Cannot override the final method from Parent"
    // public void finalMethod() { }
}