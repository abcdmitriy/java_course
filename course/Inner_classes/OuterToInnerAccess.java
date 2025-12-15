public class Outer {
    class Inner {
        private int privateInner = 1;
        int packageInner = 2;
        protected int protectedInner = 3;
        public int publicInner = 4;
    }

    void accessInner() {
        Inner inner = new Inner();
        System.out.println(inner.privateInner);
        System.out.println(inner.packageInner);
        System.out.println(inner.protectedInner);
        System.out.println(inner.publicInner);
    }
}