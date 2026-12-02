import java.util.HashSet;
import java.util.Set;

public class set {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        //Set<Integer> set = new LinkedHashSet<>();
        //Set<Integer> set = new TreeSet<>();

        /* Main difference between HashSet, LinkedHashSet, and TreeSet is
            * HashSet: It does not maintain any order of elements. It allows null values and is generally faster for basic operations like add, remove, and contains.
            * LinkedHashSet: It maintains the insertion order of elements. It also allows null values and is slightly slower than HashSet due to the overhead of maintaining the order.
            * TreeSet: It maintains a sorted order of elements based on their
            *  natural ordering or a specified comparator. It does not allow null values and is generally slower than both HashSet and LinkedHashSet due to the overhead of maintaining the sorted order.
        */ 
        Set<Integer> set2 = new HashSet<>();

        set.add(76);
        set.add(89);
        set.add(56);

        set2.add(89);
        set2.add(56);
        set2.add(41);
        
        set.addAll(set2);
        System.out.println(set);
        System.out.println(set.containsAll(set2));
        System.out.println(set.contains(56));

        set.remove(56);
        System.out.println(set);
        System.out.println(set.size());
        System.out.println(set.isEmpty());
        set.clear();
        System.out.println(set.isEmpty());
        set.add(76);
        set.add(89);
        
    }
}
