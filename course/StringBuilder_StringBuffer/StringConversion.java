public class StringConversion {
    public static void main(String[] args) {
        String str = "text";
        StringBuilder sb = new StringBuilder("builder");
        StringBuffer sf = new StringBuffer("buffer");

        // String → StringBuilder
        StringBuilder fromStr1 = new StringBuilder(str);
        // String → StringBuffer
        StringBuffer fromStr2 = new StringBuffer(str);

        // StringBuilder → String
        String fromSb1 = sb.toString();
        // StringBuffer → String
        String fromSf1 = sf.toString();

        // StringBuilder ↔ StringBuffer (через String)
        StringBuffer fromSb = new StringBuffer(sb.toString());
        StringBuilder fromSf = new StringBuilder(sf.toString());
    }
}