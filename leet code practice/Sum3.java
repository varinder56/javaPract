import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Sum3 {

    public static void main(String[] args) {
        System.out.println(threeSum(new int[]{-1,0,1,2,-1,-4}));
    }



    public  static List<List<Integer>> threeSum(int[] nums) {

       Arrays.sort(nums);
       List<List<Integer>> list = new ArrayList<>();
        for(int i =0;i<nums.length;i++)
        {   
            if(i>0 && nums[i] == nums[i-1]) continue;
            List<List<Integer>> tempTwo = twoSum(nums,-nums[i],i+1); 
            for(List<Integer> pair : tempTwo)
            {   
                list.add(Arrays.asList(pair.get(0),pair.get(1),nums[i]));
                
            }
        }
        return list;
    }

    public static   List<List<Integer>> twoSum(int[] numbers, int target,int st) {
        
    
       int i=st;
       int j=numbers.length-1;
            List<List<Integer>> result = new ArrayList<>();
       while(i<j)
       {    
            if(numbers[i]+numbers[j] > target)
            {
                j--;
            }
            else if (numbers[i]+numbers[j] < target)
            {
                i++;
            }
            else
            {
                result.add(Arrays.asList(numbers[i],numbers[j]));
            i++;
            j--;
            while(i<j && numbers[i] == numbers[i-1]) i++;
            }
       }
        return result;
    }
}