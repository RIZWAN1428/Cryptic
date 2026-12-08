import java.util.HashSet;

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