package Sliding_Window;

import java.util.HashMap;

public class PermutationString {
    public boolean permuString(String s1, String s2)
    {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for(int i=0; i<s1.length(); i++)
        {
            char c = s1.charAt(i);
            int count = map1.getOrDefault(c, 0);
            map1.put(c,count+1);

        }
        int left=0;
        for(int right=0; right<s2.length(); right++)
        {
           
            char c = s2.charAt(right);
            int count  = map2.getOrDefault(c, 0);
            map2.put(c, count+1);

            if(right-left+1 > s1.length())
            {
                char leftChar = s2.charAt(left);
                map2.put(leftChar, map2.get(leftChar)-1);
                if(map2.get(leftChar) == 0)
                    map2.remove(leftChar);
                left++;
            }
            if((right - left +1) == s1.length() && map1.equals(map2))
                return true;
        }
        return false;

    }

    public static void main(String[] args) {
        String s1  = "ab";
        String s2 = "eidbaooo";

        PermutationString ob = new PermutationString();
        boolean result = ob.permuString(s1, s2);
        System.out.print(result);
    }
}
