public class rotatedSearch {
    public static void main(String[] args) {
        System.out.println(search(new int[]{6, 7, 0, 1, 2, 3, 4},0));
    }

    public static boolean search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;

        while(low<=high)
        {
            int mid =(low+high)>>>1;
            if(nums[mid] == target) return  true;

            if(nums[low] == nums[mid] && nums[mid] == nums[high])
            {
                low++;
                high--;
            }
            else if (nums[low] <= nums[mid])
            {
                if(target >= nums[low] && target < nums[mid]) high = mid -1;
                else low = mid +1;
            }
            else if(nums[mid] <= nums[high])
            {
                if (target > nums[mid] && target <= nums[high]) low = mid +1;
                else high = mid -1;
            }

        }
        return false;
    }
}