package Sliding_Window;

import java.util.Collections;
import java.util.HashMap;

// longest/shortest substring (or subarray) where [some condition] holds --> use whole string as window.
public class LongestRepeating {
   public int characterReplacement(String s, int k) {
    if(s.length() == 0)
    {
        return 0;
    }
    HashMap<Character, Integer> map = new HashMap<>();
    int left =0;
    int max=0;
    for(int i=0; i<s.length(); i++)
    {
        char c = s.charAt(i);
        int freq = map.getOrDefault(c, 0);
        map.put(c, freq+1);
        int maxfreq = Collections.max(map.values());
        
        if(((i-left+1) - maxfreq) > k )
        {
            char leftChar = s.charAt(left); 
            map.put(leftChar, map.get(leftChar) - 1);    
            left++;
        }
        max = Math.max(max, (i-left+1));
     
    }


    return max;
}
}

// Complexity: O(n) time (the map never holds more than 26 letters, so Collections.max over it is effectively constant),
//  O(1) space (map capped at 26 entries).
