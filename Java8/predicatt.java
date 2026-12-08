import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class predicatt {
    public static void main(String[] args) {
        Predicate<String> startWithV = str -> str.toLowerCase().charAt(0) == 'v';
        Predicate<String> endsWithV = str -> str.toLowerCase().charAt(str.length() - 1) == 'v';

        Predicate<String> and = startWithV.and(endsWithV);
        Predicate<String> or = startWithV.or(endsWithV);

        Predicate<String> isEqual = Predicate.isEqual("Sun");

        System.out.println(startWithV.test("Varinder"));
        System.out.println(endsWithV.test("Varinder"));
        System.out.println(and.test("Varinder"));
        System.out.println(or.test("Varinder"));
        System.out.println(startWithV.negate().test("Varinder"));
        System.out.println(isEqual.test("Varinder"));
 
        Humann h1 = new Humann("Anyone",10);
        Humann h2 = new Humann("Anyone",10);

        Predicate<Humann> isSmall = x -> x.getAge() < 18;
        
        System.out.println(isSmall.test(h1));

        BiPredicate<Humann,Humann> isEqu = (x,y) -> x.getAge() == y.getAge();

        System.out.println(isEqu.test(h1, h2));

    }

}
 class Humann {
    int age;
    String name;

    Humann(String name,int age){
            this.name=name;
            this.age=age;
        }

        public int getAge() {
            return age;
        }
}