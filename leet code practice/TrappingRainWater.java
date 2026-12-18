public class TrappingRainWater {
    public static void main(String[] args) {
        System.out.println(trap(new int[]{4,2,0,3,2,5,0,2}));
    }

    static int trap(int[] heights)
    {
        int i = 0;
        int j = heights.length-1;
        int lmax=0;
        int rmax=0;
        int units=0;

        while(i<j)
        {
            lmax = Math.max(lmax,heights[i]);
            rmax = Math.max(rmax,heights[j]);

            if(lmax <= rmax) {units += lmax - heights[i]; i++;}
            if(rmax < lmax) {units += rmax - heights[j]; j--;}
        }
        return  units;
    }
}