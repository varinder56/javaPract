import java.util.Arrays;

public class ArrayClass {
    public static void main(String[] args) {
       int[] arr = {1, 2, 3, 4, 5,7,2,1,5,90,34};
       System.out.println("Original array: " + Arrays.toString(arr));

       System.out.println(Arrays.toString(Arrays.copyOf(arr, 3))); //Copy first 3 elements
       System.out.println(Arrays.toString(Arrays.copyOfRange(arr, 1, 4)));
       Arrays.sort(arr);
       System.out.println("Sorted array: " + Arrays.toString(arr));
       System.out.println(Arrays.binarySearch(arr, 4));
       System.out.println(Arrays.binarySearch(arr, 40));
       
       Arrays.fill(arr, 0);
       System.out.println("Filled array: " + Arrays.toString(arr));
    }
}
