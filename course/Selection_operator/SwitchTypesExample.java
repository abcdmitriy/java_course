public class SwitchTypesExample {
    enum Status { ACTIVE, INACTIVE }

    public static void main(String[] args) {
        // byte
        byte b = 1;
        switch (b) {
            case 1: break;
        }

        // short
        short s = 2;
        switch (s) {
            case 2: break;
        }

        // char
        char c = 'A';
        switch (c) {
            case 'A': break;
        }

        // int
        int i = 3;
        switch (i) {
            case 3: break;
        }

        // Integer (оболочка)
        Integer n = 4;
        switch (n) {
            case 4: break;
        }

        // String
        String str = "test";
        switch (str) {
            case "test": break;
        }

        // enum
        Status status = Status.ACTIVE;
        switch (status) {
            case ACTIVE: break;
        }
    }
}