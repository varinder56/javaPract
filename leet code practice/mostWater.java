public class mostWater {

    public  static void main(String a[])
    {
        System.out.println(maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        System.out.println(maxArea(new int[]{1, 8, 6,  8, 3, 7}));
    }

    public static int maxArea(int[] height) {
        int i=0;
        int j=height.length-1;
        int maxVol=0;
        while(i<j)
        { 
            int h = Math.min(height[i],height[j]);
            int w = j-i;
            int vol = h*w;
            if(vol > maxVol)
            {
                maxVol = vol;
            }
            if(height[j] < height[i])
            {
                j--;
            }
            else
            {
                i++;
            }
        }  
        return maxVol;
    }
}