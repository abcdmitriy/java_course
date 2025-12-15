import access.Person;
import access.PersonChild;

class Main {
    public static void main(String[] args) {
        Person p = new Person();
        p.publicName = "OK";      // OK
        // p.protectedName = "?"; // Ошибка
        // p.packageName = "?";   // Ошибка
        // p.privateName = "?";   // Ошибка

        p.publicMethod();         // OK
        // остальные — ошибка

        PersonChild pc = new PersonChild();
        pc.publicName = "OK";     // OK
        // pc.protectedName = "?"; // Ошибка (другой пакет, не внутри подкласса)
        // pc.packageName = "?";   // Ошибка
        // pc.privateName = "?";   // Ошибка

        pc.publicMethod();        // OK
        // остальные — ошибка
    }
}