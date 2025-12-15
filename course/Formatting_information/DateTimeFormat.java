import java.util.Date;

public class DateTimeFormat {
    public static void main(String[] args) {
        Date now = new Date();

        System.out.printf("Hour (24h): %tH%n", now);
        System.out.printf("Minute: %tM%n", now);
        System.out.printf("Second: %tS%n", now);
        System.out.printf("Year (4-digit): %tY%n", now);
        System.out.printf("Month name: %tB%n", now);
    }
}