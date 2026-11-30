
public class anagram {

    public static void main(String[] args) {
        System.out.println(isAnagram("Anagram", "nagaram"));
    }

    public static boolean isAnagram(String s, String t) {

        // s = s.toLowerCase();
        // t = t.toLowerCase();
        // if (s.length() != t.length()) {
        //     return false;
        // }

        // HashMap<Character, Integer> map1 = new HashMap<>();
        // HashMap<Character, Integer> map2 = new HashMap<>();

        // for (int i = 0; i < s.length(); i++) {
        //     if (map1.containsKey(s.charAt(i))) {
        //         map1.put(s.charAt(i), map1.get(s.charAt(i)) + 1);
        //     } else {
        //         map1.put(s.charAt(i), 1);
        //     }
        // }

        // for (int i = 0; i < t.length(); i++) {
        //     if (map2.containsKey(t.charAt(i))) {
        //         map2.put(t.charAt(i), map2.get(t.charAt(i)) + 1);
        //     } else {
        //         map2.put(t.charAt(i), 1);
        //     }
        // }

        // return map1.equals(map2);


          if(s.length() != t.length()){
            return false;
        }

        int[] list = new int[26];

        for(int i=0; i<s.length();i++)
        {
            list[Character.toLowerCase(s.charAt(i))-'a']++;
            list[Character.toLowerCase(t.charAt(i))-'a']--;
        }
        for(int i:list)
        {
            if(i!=0) return false;
        }
        return true;

    }
}
