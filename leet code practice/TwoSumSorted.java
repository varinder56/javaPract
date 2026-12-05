public class TwoSumSorted{
    public static void main(String arg[])
    {   
        System.out.println(java.util.Arrays.toString(twoSum(new int[]{2,3,4}, 6)));
    }

    static  int[] twoSum(int[] numbers, int target) {
        

       int i=0;
       int j=numbers.length-1;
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
                return new int[]{i+1,j+1};
            }
       }
        return new int[0];
    }
}