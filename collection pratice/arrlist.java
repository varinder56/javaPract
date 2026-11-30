
import java.util.ArrayList;
import java.util.Iterator;

public class arrlist {
    public static void main(String[] args) {
        
        ArrayList<Integer> list = new ArrayList<>();

        list.add(23);
        list.add(0,20);
        list.remove(0);
        list.remove(Integer.valueOf(23));
        list.add(45);
        list.add(48);
        list.add(2,56);
        list.set(2,50);
        System.out.println(list.get(2));
        list.contains(50);
        
        for(Integer i:list)
        {
            System.out.println(i);
        }

        Iterator<Integer> iter = list.iterator();

        while(iter.hasNext())
        {
            System.out.println(iter.next());
        }
        

        ArrayList<Integer> list2 = new ArrayList<>();

        list2.add(87);

        list.addAll(list2);
        list.addFirst(45);
        list.addLast(56);
        
        System.out.println(list);
        System.out.println(list2);
        list.clear();
        System.out.println(list);
        
        @SuppressWarnings("unchecked")
        ArrayList<Integer> copied = (ArrayList<Integer>) list2.clone();
        System.out.println(copied);

    }
}