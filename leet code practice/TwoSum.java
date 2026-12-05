import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(twoSum(new int[]{2,3,4}, 6)));
        System.out.println(java.util.Arrays.toString(twoSum(new int[]{-1,0,1,2,-1,-4}, 0)));
    }

     static int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer> map = new HashMap<>();
       int valueNeeded;
       
      

       for(int i=0;i<nums.length;i++)
       {
        valueNeeded=target-nums[i];
        if(map.containsKey(valueNeeded))
        {
            return new int[]{i,map.get(valueNeeded)};
        }
        map.put(nums[i],i);
       }
       return new int[0];
    }
}
