import java.util.ArrayDeque;
import java.util.Arrays;

public class carFleett {
    public static void main(String[] args) {
        
        System.out.println(carFleet(12,new int[]{10, 8, 0, 5, 3}, new int[]{2, 4, 1, 1, 3}));
        System.out.println(carFleet(10,new int[]{3}, new int[]{3}));
        System.out.println(carFleet(100,new int[]{0,2,4}, new int[]{4,2,1}));
        // Case 4 (Expected: 2)
        System.out.println(carFleet(9, new int[]{0, 8}, new int[]{5, 1}));

        // Case 5 (Expected: 2)
        System.out.println(carFleet(10, new int[]{0, 4}, new int[]{3, 2}));

        // Case 6 (Expected: 2)
        System.out.println(carFleet(10, new int[]{0, 4, 6}, new int[]{2, 3, 1}));

        // Case 7 (Expected: 1)
        System.out.println(carFleet(100, new int[]{0, 2, 4}, new int[]{5, 10, 1}));
        
 
    }

     public static int carFleet(int target, int[] position, int[] speed) {

        ArrayDeque<Double> stack = new ArrayDeque<>();

        int n = position.length;
        int[][] cars = new int[n][2];
        for (int i= 0; i<n;i++)
        {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        
        Arrays.sort(cars,(a,b)-> a[0] - b[0]);
        
        for(int i=0; i<n;i++)
        {   
            double timeToReach = (double) (target-cars[i][0])/cars[i][1];

            while(!stack.isEmpty() && timeToReach >= stack.peek())
            {
                stack.pop();
            }
            stack.push(timeToReach);
            //System.out.println(stack);
        }

        int fleet = 0;
        while(!stack.isEmpty())
            {
                stack.pop();
                 fleet++;
            } 
        return fleet;

    }
}