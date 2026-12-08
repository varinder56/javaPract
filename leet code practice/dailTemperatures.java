import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class dailTemperatures {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(dailyTemperatures(new int[]{73,74,75,71,69,72,76,73})));
    }

     public static int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=0; i<temperatures.length;i++)
        {   
           while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()])
           {
             int pop = stack.pop();
             temperatures[pop] = i - pop;
           }
           stack.push(i);
            
        }

        while(!stack.isEmpty()) temperatures[stack.pop()] = 0;
        return temperatures;
    }
}