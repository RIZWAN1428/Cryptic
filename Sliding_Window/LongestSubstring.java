package Sliding_Window;

import java.util.HashSet;

public class LongestSubstring {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> c = new HashSet<>();
        int left = 0;
        int max = 0;

        for (int i=0; i<s.length(); i++)
        {
            while (c.contains(s.charAt(i))) {
                c.remove(s.charAt(left));
                left++;
            }   
            c.add(s.charAt(i));
            max = Math.max(max, i-left+1);
        }
        return max;
    }
}
