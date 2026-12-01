import java.util.*;
public class groupAnagrams {
public static void main(String[] args) {
    String[] strs = {"eat","tea","tan","ate","nat","bat"};
    List<List<String>> groupedAnagrams = groupAnagrams(strs);
    System.out.println(groupedAnagrams);
}

    public static List<List<String>> groupAnagrams(String[] strs) 
    {
    
        HashMap<String,List<String>> map = new HashMap<>();
        for(String word : strs)
        {   String key = Fingerprint(word);
            if(map.containsKey(key))
            {
                map.get(key).add(word);
            }
            else
            {   List<String> group = new ArrayList<>();
                group.add(word);
                map.put(key,group);
            }
        }
        return new ArrayList<>(map.values());
    }
        static String Fingerprint(String A)
        {

            int[] map = new int[26];
        
            for(int i=0; i<A.length();i++)
            {
                map[A.charAt(i)-'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<26;i++)
            {
                sb.append(map[i]);
                sb.append('@');
            }
            return sb.toString();
        }   
    
}