import java.util.List;
import java.util.Arrays;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Consumerr {
    public static void main(String[] args) {
        Consumer<List<Integer>> con1 = list -> {
            for (Integer i : list) {
                System.out.println(i);
            }
        };

        Consumer<List<Integer>> con2 = list -> {
            for (Integer i : list) {
                System.out.println(i + "hi");
            }
        };

    con2.andThen(con1).accept(Arrays.asList(1,2,5,6));

    BiConsumer<Integer,Integer> con = (x,y) -> System.out.println(x+y);

    con.accept(2, 5);
        
    }

}
