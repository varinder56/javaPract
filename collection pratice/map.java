import java.util.Map;
import java.util.TreeMap;

public class map {
    public static void main(String[] args) {
        //Map<String, Integer> map = new HashMap<>(); //Unsorted map O(1)
        Map<String, Integer> map = new TreeMap<>(); //Sorted map according to keys Ologn


        map.put("apple", 5);
        map.put("banana", 10);
        System.out.println(map.get("apple"));
        map.remove("banana");
        map.putIfAbsent("orange", 15);
        map.putIfAbsent("orange", 17);
        System.out.println(map.get("orange"));
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry);
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        for(String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }

        for(Integer value : map.values()) {
            System.out.println(value);
        }

        System.out.println(map.containsKey("apple"));
        System.out.println(map.containsValue(10));
        System.out.println(map.size());
        System.out.println(map.isEmpty());
        System.out.println(map.toString());
        System.out.println(map.hashCode());
        System.out.println(map.equals(map));
    }
}