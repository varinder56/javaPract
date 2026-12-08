import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Supplierrr {
    public static void main(String[] args) {
        Supplier<Integer> supplier = () -> 100;

        Predicate<Integer> isEven = x -> x%2==0;

        Function<Integer,Integer> func = x -> x*2;

        Consumer<Integer> consumer = x -> System.out.println(x);
        

        if(isEven.test(supplier.get()))
        {
            consumer.accept(func.apply(supplier.get()));
        }
    }
}
