package Basics;

import java.util.HashSet;

public class containsDuplicate {
    
    public boolean  contDuplicate(int[] numbers)
    {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<numbers.length; i++)
        {
            
            if(set.contains(numbers[i]))
            {
                return true;
            }
            set.add(numbers[i]);
        }

        return false;
    } 
}


// O(n) time, O(n) space.