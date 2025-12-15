package access;

public class Person {
    public String publicName = "Public";
    protected String protectedName = "Protected";
    String packageName = "Package"; // default (package-private)
    private String privateName = "Private";

    public void publicMethod() {}
    protected void protectedMethod() {}
    void packageMethod() {} // default
    private void privateMethod() {}
}