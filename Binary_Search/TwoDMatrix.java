package Binary_Search;

public class TwoDMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int left= 0;
        int rows = matrix.length;
        int cols = matrix[0].length;
        int right = rows*cols - 1;

        while (left <= right) {
            
            int mid = (left+right) / 2;
            int row = mid / cols;
            int col = mid % cols;
        
            if(target == matrix[row][col])
                return true;
            else if(target < matrix[row][col])
                right = mid-1;
            else
                left = mid + 1;
        }
        return false;
    }
}

// O(log(m·n)) time, O(1) space