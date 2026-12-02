import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class ComparableDemo {
    public static void main(String[] args){
        ArrayList<Human> list = new ArrayList<>();

        list.add(new Human("John", 25));
        list.add(new Human("Alice", 30));
        list.add(new Human("Bob", 20));
        list.add(new Human("Bob", 20));
        list.add(new Human("Bob", 21));


        for(Human human : list){
            System.out.println(human);
        }
        
        System.out.println("After sorting:");
        Collections.sort(list, (h1, h2) -> h1.getName().compareTo(h2.getName()));
        // This works without implementing the `Comparable` interface because we already define how it would compare based on the hash code. 
        for(Human human : list){
            System.out.println(human);
        }
        
        
        
        System.out.println("After sorting:");
        Collections.sort(list, new Comparator<Human>(){ //This is the long form of the above lambda expression. 
            @Override 
            public int compare(Human h1, Human h2){
                return h1.getName().compareTo(h2.getName());

            }
        });
        for(Human human : list){
            System.out.println(human);
        }

        Collections.sort(list);
        //for the For the above, we have to implement the `Comparable` interface. 
        System.out.println("After sorting:");
        for(Human human : list){
            System.out.println(human);
        }

        Human h1 = new Human("Bob", 20);
        Human h2 = new Human("Bob", 20);

        System.out.println(h1.compareTo(h2));
    }
}

class Human implements Comparable<Human> {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override 
    public int compareTo(Human other) {
        return this.age - other.age; 
    }

    @Override
    public String toString() {
        return "Human{name='" + name + "', age=" + age + "}";
    }

   
}