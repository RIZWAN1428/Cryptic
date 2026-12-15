//the problem asks about a contiguous chunk — consecutive elements in an array or substring — 
// and wants the longest / shortest / max / min / sum of it. That's sliding window.
//The idea: instead of re-adding every chunk from scratch, you keep a "window" and slide it — 
// add what enters on the right, drop what leaves on the left. Reuse the old work.

package Sliding_Window;

public class MaxSum {
    
    public int maxSum(int[] nums, int k) {
        
        int windowSum = 0;
        for(int i=0; i<k; i++)
        {
            windowSum += nums[i];
        }

        int max = windowSum;
        for(int i=k; i<nums.length; i++){
            windowSum += nums[i] - nums[i-k];    // add new, drop old
            max = Math.max(max, windowSum);      // keep the biggest
        }

        return max;
    }

    public static void main(String[] args){
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k =3;
        MaxSum ms = new MaxSum();
        int result = ms.maxSum(nums, k);
        System.out.println(result);
    }
}


//Lock this distinction in:

// Time = how many operations → loops affect this
// Space = how much extra memory → loops do not affect this; growing data structures (like a HashSet) do

// like our hash solution was O(n) space? That's because the HashSet grew with n. Here, nothing grows → O(1).