import java.time.LocalDateTime;
public class DateTime {
    public static void main(String args[])
    {
        System.out.println("today "+LocalDateTime.now());
        System.out.println("specific  "+LocalDateTime.of(2023,12,14,15,45,59));
        System.out.println("specific  "+LocalDateTime.parse("2023-12-14T15:45:40"));

        //baki function same a
    }
}
