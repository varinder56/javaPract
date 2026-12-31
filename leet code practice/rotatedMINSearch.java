public class rotatedMINSearch {
    public static void main(String[] args) {
        System.out.println(findMin(new int[]{3,4,5,1,2}));
    }

     public static int findMin(int[] nums) {
        int low = 0;
        int high = nums.length-1;

        while(low<high)
        {
            int mid = (low+high)>>>1;

            if(nums[mid] > nums[high]) low = mid +1;
            else high = mid;
            
        }
        return nums[high];
    }
}