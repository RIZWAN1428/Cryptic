package Sliding_Window;

import java.util.HashMap;

public class MinWindow {

    public String minWindow(String s, String t) {
        HashMap<Character, Integer> need = new HashMap<>();
        HashMap<Character, Integer> count = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int minLen = Integer.MAX_VALUE;   // best (smallest) window length
        int start = 0;                    // where that best window begins

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            count.put(c, count.getOrDefault(c, 0) + 1);      // grow

            while (hasAll(count, need)) {                     // valid → try to shrink
                if (right - left + 1 < minLen) {              // smaller than best?
                    minLen = right - left + 1;
                    start = left;
                }
                char leftChar = s.charAt(left);              // shrink from left
                count.put(leftChar, count.get(leftChar) - 1);
                if (count.get(leftChar) == 0) count.remove(leftChar);
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }

    public boolean hasAll(HashMap<Character, Integer> count, HashMap<Character, Integer> need) {
        for (var entry : need.entrySet()) {
            if (count.getOrDefault(entry.getKey(), 0) < entry.getValue()) return false;
        }
        return true;
    }
}