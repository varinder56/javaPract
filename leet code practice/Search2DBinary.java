public class Search2DBinary {
    public static void main(String[] args) {
        System.out.println(searchMatrix(new int[][]{{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 5));
        System.out.println(searchMatrix(new int[][]{{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 0));
    }

     public static  boolean searchMatrix(int[][] matrix, int target) {
        int beg =0;
        int cols = matrix[0].length;
        int rows = matrix.length;
        int end = (rows*cols)-1;

        while(beg<=end)
        {
            int mid = (beg+end) >>> 1;
            int i = mid / cols;
            int j = mid % cols;

            if(matrix[i][j] == target) return true;
            else if(matrix[i][j] > target) end = mid-1;
            else beg = mid +1;
        }
        return false;
    }
}