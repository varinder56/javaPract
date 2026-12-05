import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class Durationn {
    public static void main(String args[])
    {   
        Instant st = Instant.now();
        for(long i=0;i<1000000000;i++)
        {

        }
        Instant end = Instant.now();
        System.out.println(Duration.between(st, end));
        System.out.println(Duration.ofMinutes(56));
        System.out.println(Duration.ofNanos(56666666));
        System.out.println(Duration.of(55,ChronoUnit.HOURS));
        
        Duration d1 = Duration.ofDays(45);
        Duration d2 = Duration.ofDays(50);

        System.out.println(d1.compareTo(d2)); // duration is for small things hrs , min sec etc


        // duration.toHours(),
        //     duration.toMinutesPart(),
        //     duration.toSecondsPart()
    }
}
