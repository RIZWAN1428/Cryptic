package Basics;

import java.util.HashMap;

public class ValidAnagram{

    public boolean valAnagram(String s1,  String s2)
    {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        for (int i=0; i<s1.length(); i++)
        {   
            char c = s1.charAt(i);
            int count = map1.getOrDefault(c, 0);
            map1.put(c, count+1);
        }
        for (int i=0; i<s2.length(); i++)
        {   
            char c = s2.charAt(i);
            int count = map2.getOrDefault(c, 0);
            map2.put(c, count+1);
        }
        // if (map1.equals(map2))
        // {
        //     return true;
        // }

        // return false;
        return map1.equals(map2);

    }

    public static void main(String[] args) {
        
        String s1 = "sillnt";
        String s2 = "tnllis";

        ValidAnagram ob = new ValidAnagram();
        boolean result = ob.valAnagram(s1, s2);
        System.out.println(result);
    }
}