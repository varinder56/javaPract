import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;

public class topKFrequentElements {

    public static void main(String[] args) {
        int[] nums = { 5,5,1, 1, 1, 2, 2, 3 };
        int k = 2;
        int[] result = topKFrequent(nums, k);
        for (int num : result) {
            System.out.print(num + " ");
        }
    }

    static int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
           map.compute(nums[i],(key, freq)-> freq==null ? 1: freq+1);
        }

        ArrayList<Entry<Integer, Integer>> entries = new ArrayList<>(map.entrySet());

        entries.sort((a,b)-> b.getValue() - a.getValue()); 
        

        int [] result = new int[k];
        for(int i=0; i<k; i++){
            result[i] = entries.get(i).getKey();
        }
        
        return result;

    }
}