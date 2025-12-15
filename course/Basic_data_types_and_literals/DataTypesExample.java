public class DataTypesExample {
    public static void main(String[] args) {
        byte    byteVal    = 100;
        short   shortVal   = 1000;
        int     intVal     = 1_000_000;
        long    longVal    = 100_000_000L;
        float   floatVal   = 3.14f;
        double  doubleVal  = 2.718;
        char    charVal    = 'A';
        boolean boolVal    = true;

        String  stringVal  = "Привет";
        Integer integerVal = 42;

        System.out.println("byte: "    + byteVal    + " (default: 0)");
        System.out.println("short: "   + shortVal   + " (default: 0)");
        System.out.println("int: "     + intVal     + " (default: 0)");
        System.out.println("long: "    + longVal    + " (default: 0L)");
        System.out.println("float: "   + floatVal   + " (default: 0.0f)");
        System.out.println("double: "  + doubleVal  + " (default: 0.0)");
        System.out.println("char: '"   + charVal    + "' (default: '\\u0000')");
        System.out.println("boolean: " + boolVal    + " (default: false)");
        System.out.println("String: "  + stringVal  + " (null possible)");
        System.out.println("Integer: " + integerVal + " (null possible)");

        String nullString = null;
        Integer nullInt = null;
        System.out.println("nullString = " + nullString);
        System.out.println("nullInt = " + nullInt);
    }
}