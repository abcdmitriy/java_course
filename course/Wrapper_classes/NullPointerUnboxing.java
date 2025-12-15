public class NullPointerUnboxing {
    public static void main(String[] args) {
        Integer nullInt = null;
        // int i = nullInt; // NullPointerException при распаковке
        try {
            int i = nullInt;
        } catch (NullPointerException e) {
            System.out.println("NPE при распаковке null");
        }
    }
}