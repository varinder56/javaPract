
import java.time.Instant;
import java.time.ZoneId;

public class instant {
    public static void main(String argsooo[])
    {
            System.out.println(System.currentTimeMillis()); // tis gives current timestamp in milliseconds  since i january 1970 UTC

            System.out.println(Instant.now()); // since 1 jan 1970 utc , Z~UTC
            System.out.println(Instant.EPOCH);
            
            System.out.println(Instant.ofEpochMilli(1796457503));

            System.out.println(Instant.now().atZone(ZoneId.of("Europe/Lisbon")));
            // same LOCALDATE wale function as it is 
    }
}
