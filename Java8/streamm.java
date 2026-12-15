import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;


public class streamm {
    public static void main(String[] args) {
        int[] array = new int[]{12,5,5,9,78,9,5,6,5565,45};

        
        Arrays.stream(array).filter(n->n%2==0).forEach(System.out::println);

        Stream<Integer> stm1 = Stream.of(1,5,6,8,4,78,7);
        
        Stream<Integer> stm2 = Stream.iterate(0,n->n+1).limit(100); //100 exlusive

        Stream<String> stm3 = Stream.generate(()->"hello").limit(6);
        
        long y = stm3.count();
        System.out.println(y);

        Stream<Integer> stm4 = Stream.generate(()-> (int) Math.random()*100).limit(7);


       

        List<Integer> list1 = stm2.filter(n->n%2==0).collect(Collectors.toList());
        System.out.println(list1);

        List<Integer> list2 = list1.stream().map(x->x*10).collect((Collectors.toList()));
        System.out.println(list2);

        List<Integer> lis = List.of(1,2,8,4,5,8,4);

        List<Integer> list3 = lis.stream().distinct().sorted().peek(x->System.out.println(x)).skip(1).collect(Collectors.toList());
        System.out.println(list3);
        
        int  yo = stm1.peek(x->System.out.println(x)).max((a,b)-> a-b).get();
        System.out.println(yo);
        System.out.println();


            
    
    List<Integer> list = IntStream.range(0, 500_000).boxed().collect(Collectors.toList());

    // Warm-up loop so JIT compilation doesn't skew the benchmark
    for (int i = 0; i < 5; i++) {
        list.stream().filter(x -> isPrime(x)).count();
        list.parallelStream().filter(x -> isPrime(x)).count();
    }
    /*
 * BENCHMARKING & PARALLEL STREAM NOTES:
 * 1. JIT Warm-Up: The JVM starts in slow interpreter mode and uses the Just-In-Time (JIT)
 *    compiler to optimize "hot" loops into native machine code after several runs. Running
 *    a warm-up loop beforehand ensures class loading, ForkJoinPool thread creation, and
 *    JIT compilation finish before timing starts, preventing first-run bias.
 * 
 * 2. When Parallelism Pays Off (N * Q Model): Parallel streams split work across CPU cores,
 *    which adds thread-coordination overhead. Parallelism is only faster when total work
 *    (N elements * Q cost per element) outweighs that overhead—either with heavy CPU work per
 *    item (e.g., primes, math, crypto) or massive primitive ranges (IntStream/LongStream)
 *    that avoid List<Integer> heap/unboxing bottlenecks.
 * 
 */

    Instant simpStart = Instant.now();
    long h = list.stream().filter(x -> isPrime(x)).count();
    Instant simpEnd = Instant.now();
    System.out.println("Sequential: " + Duration.between(simpStart, simpEnd).toMillis() + " ms");

    Instant parStart = Instant.now();
    long g = list.parallelStream().filter(x -> isPrime(x)).count();
    Instant parEnd = Instant.now();
    System.out.println("Parallel:   " + Duration.between(parStart, parEnd).toMillis() + " ms");
            
            


       

    }

    private static boolean isPrime(Integer x) {
        if (x < 2) {
            return false;
        }

        for (int divisor = 2; divisor <= x / divisor; divisor++) {
            if (x % divisor == 0) {
                return false;
            }
        }

        return true;
    }

}