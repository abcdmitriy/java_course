import java.io.*;

public class InputStreamExample {
    public static void main(String[] args) throws IOException {
        try (InputStream in = new ByteArrayInputStream("Hello".getBytes())) {
            int b;
            while ((b = in.read()) != -1) {
                System.out.print((char) b);
            }
        }
    }
}