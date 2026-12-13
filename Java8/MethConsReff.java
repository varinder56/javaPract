import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MethConsReff {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("huhu","guhu","Huju");

        // for(String name : names)
        // {
        //     doo(name);
        // }

        names.forEach(MethConsReff::doo);

        List<yoo> yoos = names.stream().map(name -> new yoo(name)).collect(Collectors.toList());

        List<yoo> koos = names.stream().map(yoo::new ).collect(Collectors.toList());

        System.out.println(yoos);
        System.out.println(koos);
        
    }

    static void doo(String s){
        System.out.println(s);
    }


}

class yoo{
    String name;
    
    yoo(String s){
        name=s;
    }

    @Override
    public String toString() {
        return "{"+name+"} ";
    }
}