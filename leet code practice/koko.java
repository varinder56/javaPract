
public class koko {
    public static void main(String[] args) {
        System.out.println(minEatingSpeed( new int[]{30, 11, 23, 4, 20},5));
    }

    public static int minEatingSpeed(int[] piles , int h)
    {
        int low = 1;
        int high = 0;
        for (int i : piles) if(i > high) high=i;

        int ans =0;
        while (low<=high) 
        {
            int mid = (low+high) >>> 1;
            long hr = 0;
            
            for (int i = 0; i < piles.length; i++)
            {
                hr += piles[i]/mid;
                if(piles[i] % mid != 0) hr++;
            }

            if(hr <= h)
            {
                ans = mid;
                high = mid -1;
            }
            else low = mid + 1;
        }
        return  ans;
    }
}