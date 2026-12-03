import java.util.HashSet;

public class LongestConseEle {

    public static void main(String[] args) {
        System.out.println(longestConsecutive(new int[] { 100, 4, 200, 1, 3, 2 }));
        System.out.println(longestConsecutive(new int[] { 1,0,1,2 }));
        System.out.println(longestConsecutive(new int[] { 1, 2, 10, 11, 12 }));
    }

    public static int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        System.err.println(set);
        int count = 0;
        int streak = 0;
        for (int num : set) {
            if(!set.contains(num-1))
            {   
                count++;
                while(set.contains(num+1))
                {
                    count++;
                    num++;
                }
            }
            streak = Math.max(streak,count);
            count=0;

        }


        return streak;
    }
}
