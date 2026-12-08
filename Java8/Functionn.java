import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;



public class Functionn {
    public static void main(String[] args) {
        Function<Integer,Integer> dub = x -> x*2;
        System.out.println(dub.apply(2));
        Function<Integer,Integer> cube = x-> x*x*x;
        System.out.println(cube.apply(2));

        Function<Integer,Integer> yo = cube.andThen(dub);
        Function<Integer,Integer> yu = dub.andThen(cube);
        Function<Integer,Integer> yi = cube.compose(dub); //`compose` just behaves as the reverse of `andThen`. 

        System.out.println(yo.apply(2));
        System.out.println(yu.apply(2));
        System.out.println(yi.apply(2));

        Function<List<Man>,List<Man>> olderMan = list -> {
            List<Man> res = new ArrayList<>();
             for(Man man : list)
             {
                if(man.age>50) res.add(man);
             }
             return res;
        };


        Man m1 = new Man(null, 0);
        Man m2 = new Man(null,51);
        Man m3 = new Man(null,59);

        System.out.println(olderMan.apply(Arrays.asList(m1,m2,m3)));


        Function<String,String> identityFunc = Function.identity();
        System.out.println(identityFunc.apply("Varinder"));  //it is a useless function. It gives, as it is, what the input is. 

         UnaryOperator<Integer> func = x -> x*2;

        System.out.println(func.apply(2));

        BiFunction<String,String,Integer> joinlen = (x,y) -> x.length() +  y.length();
        System.out.println(joinlen.apply("Varinder", "Varinder"));

        BinaryOperator<String> funcc = (s,s2) -> s+s2;
        System.out.println(funcc.apply("Varinder", " Singh"));

        
    }
}

class Man{
    int age;
    String name;

    Man(String name,int age){
        this.age=age;
        this.name=name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Man{name='" + name + "', age=" + age + "}";
    }
}