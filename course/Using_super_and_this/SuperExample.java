class SuperExample {
    public static void main(String[] args) {
        Child child = new Child();
        child.useSuper();
    }
}

class Parent {
    int value = 10;

    Parent() {
        System.out.println("Конструктор Parent");
    }

    void show() {
        System.out.println("Parent.show()");
    }
}

class Child extends Parent {
    int value = 20;

    Child() {
        super(); // вызов конструктора суперкласса
    }

    void useSuper() {
        int parentValue = super.value;    // доступ к полю суперкласса
        super.show();                    // вызов метода суперкласса
    }
}