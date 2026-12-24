package Basics;

import java.util.HashMap;

public class CountVowels {


    public int countVowels(String s)
    {
        // HashMap<Character, Integer> map = new HashMap<>();
        int count =0;
        for(int i=0; i<s.length(); i++)
            {   
                
                char c = s.charAt(i);
                if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                {
                    // int count = map.getOrDefault(c, 0);
                    // map.put(c, count+1);
                    count++;
                }
            }

        return count;
    }
    public static void main(String[] args) {
        String test = "akkadbakkadeeeeee";

        CountVowels ob = new CountVowels();
        System.out.println(ob.countVowels(test));
    }
}
