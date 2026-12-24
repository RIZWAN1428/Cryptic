package Sliding_Window;

import java.util.Collections;
import java.util.HashMap;

public class LongestRepeating {
   public int characterReplacement(String s, int k) {
    HashMap<Character, Integer> count = new HashMap<>();
    int max = 0, left = 0;

    for (int i = 0; i < s.length(); i++) {
        char ch = s.charAt(i);
        count.put(ch, count.getOrDefault(ch, 0) + 1);

        int maxFreq = Collections.max(count.values());

        while ((i - left + 1) - maxFreq > k) {
            char leftChar = s.charAt(left);   // the one LEAVING
            count.put(leftChar, count.get(leftChar) - 1);
            left++;                            // shrink forward
        }

        max = Math.max(max, i - left + 1);
    }
    return max;
}
}
