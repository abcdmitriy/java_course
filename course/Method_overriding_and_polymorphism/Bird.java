class Bird {
    void fly() {}
}

class Sparrow extends Bird {
    // Предположим, ошибочно написали fli вместо fly
    // Без @Override компилятор не заметит ошибку — это будет новый метод
    // С @Override:
    @Override
    void fli() {} // Ошибка компиляции: "Method does not override method from its superclass"
}