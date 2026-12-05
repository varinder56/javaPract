import java.time.LocalTime;


public class Time {
    public static void main(String args[])
    {
        System.out.println("Current time: " + LocalTime.now());

        System.out.println("Specific time: " + LocalTime.of(14, 30, 0));

        System.out.println("Parsed time: " + LocalTime.parse("14:30:00"));

        System.out.println("Time after 2 hours: " + LocalTime.now().plusHours(2));

        System.out.println("Time before 30 minutes: " + LocalTime.now().minusMinutes(30));

        System.out.println("Is current time before 3 PM? " + LocalTime.now().isBefore(LocalTime.of(15, 0)));

        System.out.println("Is current time after 9 AM? " + LocalTime.now().isAfter(LocalTime.of(9, 0)));

        System.out.println("Is current time equal to 12 PM? " + LocalTime.now().equals(LocalTime.of(12, 0)));

        System.out.println("Hour of the day: " + LocalTime.now().getHour());
        System.out.println("Minute of the hour: " + LocalTime.now().getMinute());
        System.out.println("Second of the minute: " + LocalTime.now().getSecond());
        System.out.println("nano second"+LocalTime.now().getNano());
        System.out.println("class "+ LocalTime.now().getClass());
        

    }
}
