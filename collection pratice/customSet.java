import java.util.HashSet;
import java.util.Objects;
public class customSet {
    public static void main(String[] args){
        HashSet<Human> set = new HashSet<>();

        set.add(new Human("John", 25));
        set.add(new Human("Alice", 30));
        set.add(new Human("Bob", 20));
        set.add(new Human("Bob", 20));
        set.add(new Human("Bob", 21));

        for(Human human : set){
            System.out.println(human);
        }
    }
}

class Human {
    private String name;
    private int age;

    public Human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Human{name='" + name + "', age=" + age + "}";
    }

    @Override 
    public int hashCode() {
        return Objects.hash(age);
    }

    @Override 
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Human human = (Human) obj;
        return age == human.age;
    }   
}