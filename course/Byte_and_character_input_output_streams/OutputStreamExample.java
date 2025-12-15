import java.io.*;

public class OutputStreamExample {
    public static void main(String[] args) throws IOException {
        try (OutputStream out = new ByteArrayOutputStream()) {
            out.write('H');
            out.write('i');
            // Содержимое можно получить, если нужно, через ((ByteArrayOutputStream) out).toByteArray()
        }
    }
}