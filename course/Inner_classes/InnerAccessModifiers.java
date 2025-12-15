public class Outer {
    private class PrivateInner {}
    class PackageInner {}
    protected class ProtectedInner {}
    public class PublicInner {}
}

class SamePackage {
    void test() {
        Outer o = new Outer();
        // o.new PrivateInner();      // Ошибка — private
        o.new PackageInner();         // OK — тот же пакет
        o.new ProtectedInner();       // OK — тот же пакет
        o.new PublicInner();          // OK — public
    }
}