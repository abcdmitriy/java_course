package other;

import access.Person;

public class OtherClass {
    public void testAccess(Person p) {
        p.publicName = "OK";      // OK
        // p.protectedName = "?"; // Ошибка (не подкласс и не тот пакет)
        // p.packageName = "?";   // Ошибка (другой пакет)
        // p.privateName = "?";   // Ошибка

        p.publicMethod();         // OK
        // p.protectedMethod();   // Ошибка
        // p.packageMethod();     // Ошибка
        // p.privateMethod();     // Ошибка
    }
}