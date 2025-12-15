interface MyInterface {
    default void defaultMethod() {
        System.out.println("Default method");
    }

    static void staticMethod() {
        System.out.println("Static method");
    }
}

class MyClass implements MyInterface {}

class DefaultStaticInterface {
    public static void main(String[] args) {
        MyClass obj = new MyClass();

        // Вызов default-метода через экземпляр
        obj.defaultMethod();

        // Вызов static-метода через имя интерфейса
        MyInterface.staticMethod();

        // Default-метод также доступен через интерфейсную ссылку
        MyInterface ref = new MyClass();
        ref.defaultMethod();
    }
}