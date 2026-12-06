import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

public class Zone {
    public static void main(String args[])
    {
        
        Set<String> zones = ZoneId.getAvailableZoneIds();
        
        zones.forEach(System.out::println);
        
        System.out.println("Indi time"+ZonedDateTime.now());
        System.out.println("Portugal Time: "+ZonedDateTime.now(ZoneId.of("Europe/Lisbon")));
       //baki same function
            

    }
}
