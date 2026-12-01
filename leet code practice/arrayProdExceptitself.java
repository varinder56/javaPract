class arrayProdExceptitself {

    public static void main(String[] args) {
        
        int[] nums = {1,2,3,4};
        int[] result = productExceptSelf(nums);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
    }

    
    static  int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];

           int prefix = 1;
           for(int i=0 ; i<nums.length;i++)
           {
                result[i] = prefix;
                prefix = prefix * nums[i];
           }
           int suffix = 1;
           for(int i=nums.length-1;i>=0;i--)
           {
                result[i] = result[i] * suffix;
                suffix = suffix * nums[i];
           }
            
       
        return result;

    }

    // static int[] productExceptSelf(int[] nums) {
    //     int[] result = new int[nums.length];
    //     for (int i=0;i<nums.length;i++)
    //     {   int subResult = 1;
    //         for(int j=0;j<nums.length;j++)
    //         {
    //             if(i!=j)
    //             {
    //                 subResult = subResult * nums[j];
    //             }
    //         }
    //         result[i]=subResult;
    //     }
    //     return result;
    // }
}