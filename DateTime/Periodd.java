import java.time.LocalDate;
import java.time.Period;

public class Periodd {
    public static void main(String[] args) {
        System.out.println(Period.between(LocalDate.now(), LocalDate.of(2005,06,07)));

        //baki same function duration wale 

        // period.getYears(),
        //     period.getMonths(),
        //     period.getDays(),
    }
}
