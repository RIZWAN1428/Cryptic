import java.util.HashSet;
//unsorted, so use hashset
public boolean hasPairWithSum(int[] nums, int target){
    
    HashSet<Integer> rem = new HashSet<>();
    for(int num : nums){
        if(rem.contains(target - num)){
            return true;
        }
        
        rem.add(num);
    }
    return false;
}

//Time: O(n) : one walk through the array.
//Space: O(n) : the notebook can hold up to n numbers.

//Sorted, so use TwoPointers
//logic:-
/*Walk nums = [1, 3, 4, 7, 9], target = 11:

1 + 9 = 10 → too small → left moves
3 + 9 = 12 → too big → right moves
3 + 7 = 10 → too small → left moves
4 + 7 = 11 → found
 */
public boolean hasPairWithSum(int[] nums, int target){

    int left=0, right= nums.length - 1;
    while(left < right){
        int sum = nums[left] + nums[right]; 
        if(sum < target)
            left++;
        else if(sum > target) right--;
        else return true;
    }

    return false;
}

//Why O(1) space: the extra memory we created — just left, right, sum. Three int variables. That's it.

// It doesn't matter if the array has 10 numbers or 10 million — we still only use those few variables. Extra memory doesn't grow with input size → O(1).

// if we Compare to the hash version: that stored up to n numbers in the notebook → extra memory grew with the array → O(n). That's the trade: two-pointer saves space, but needs the array sorted first.

/*"have I seen it?" → hash set (works unsorted, costs O(n) space)
sorted + find a pair → two pointers (O(1) space)
 */