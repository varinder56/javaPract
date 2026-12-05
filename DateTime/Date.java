import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Date{
    public static void main(String[] args)
    {
        LocalDate today = LocalDate.now();

        System.out.println("Today's date: " + today);

        LocalDate specificDate = LocalDate.of(2023, 5, 15);
        System.out.println("Specific date: " + specificDate);

        LocalDate parsedDate = LocalDate.parse("2023-05-15");
        System.out.println("Parsed date: " + parsedDate);

        LocalDate tomorrow = today.plusDays(1);
        System.out.println("Tomorrow's date: " + tomorrow);

        LocalDate yesterday = today.minusDays(1);
        System.out.println("Yesterday's date: " + yesterday);

        LocalDate pastMonth = today.minusMonths(1);
        System.out.println("Date one month ago: " + pastMonth);

        LocalDate firstDayOfYear = today.withDayOfYear(1);
        System.out.println("First day of the year: " + firstDayOfYear);


        System.out.println(today.isAfter(yesterday));


        System.out.println(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM /yyy")));

        System.out.println(LocalDate.parse("7 6 2005",DateTimeFormatter.ofPattern("d M yyyy")));
        
        System.out.println(ZonedDateTime.parse("7 6 2005 11:50 +05:30",DateTimeFormatter.ofPattern("d M yyyy HH:mm XXX")));
        System.out.println(LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE));
    }
}