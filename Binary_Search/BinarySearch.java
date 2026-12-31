package Binary_Search;

public class BinarySearch {
    
    public int search(int[] nums, int target) {
        
        int left = 0;
        int right = nums.length - 1;
        

        while(left <= right)
        {
            int mid = (left + right) / 2 ;
            if(target == nums[mid])
                return mid;
            if(target < nums[mid])
                right =  mid-1;
            if(target > nums[mid])
                left = mid+1;
            
        }
        return -1;
    }
}

// O(log n) time, O(1) space