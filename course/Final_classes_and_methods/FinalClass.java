final class FinalClass {
    public void method() {}
}

// Ошибка компиляции: "Cannot inherit from final 'FinalClass'"
// class SubClass extends FinalClass { }