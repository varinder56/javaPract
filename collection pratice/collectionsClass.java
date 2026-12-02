import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class collectionsClass { // Collections class is different from the Collection interface. Notice the S in the class Collections. 
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        System.out.println("Original list: " + list);

        Collections.reverse(list);
        System.out.println("Reversed list: " + list);

        Collections.shuffle(list);
        System.out.println("Shuffled list: " + list);

        Collections.sort(list);
        System.out.println("Sorted list: " + list);
        
        Collections.sort(list,Collections.reverseOrder()); 
      //  Collections.sort(list,Comparator.reverseOrder()); 
        System.out.println("Sorted reverse list: " + list);

        int index = Collections.binarySearch(list, 3);
        System.out.println("Index of 3: " + index);

        Collections.fill(list, 0);
        System.out.println("Filled list: " + list);

        System.out.println("Max value: " + Collections.max(list));
        System.out.println("Min value: " + Collections.min(list));
        System.out.println("Frequency of 0: " + Collections.frequency(list, 0));

         
    }
}
