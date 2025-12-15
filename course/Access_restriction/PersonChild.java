package access;

public class PersonChild extends Person {
    public void testAccess() {
        publicName = "OK";        // OK
        protectedName = "OK";     // OK
        packageName = "OK";       // OK (тот же пакет)
        // privateName = "NO";    // Ошибка

        publicMethod();           // OK
        protectedMethod();        // OK
        packageMethod();          // OK
        // privateMethod();       // Ошибка
    }
}