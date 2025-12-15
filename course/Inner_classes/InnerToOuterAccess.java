public class Outer {
    private int privateField = 1;
    int packageField = 2;
    protected int protectedField = 3;
    public int publicField = 4;

    class Inner {
        void accessOuter() {
            System.out.println(privateField);
            System.out.println(packageField);
            System.out.println(protectedField);
            System.out.println(publicField);
        }
    }
}