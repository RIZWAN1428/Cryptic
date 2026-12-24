package Basics;

import java.util.HashMap;

public class CountCharacter {

    public HashMap countChar(String s)
    {
        HashMap<Character, Integer> map = new HashMap<>();
    
        for(int i=0; i<s.length(); i++)
        {
            char c = s.charAt(i);
            int count = map.getOrDefault(c, 0);
            map.put(c, count+1);
        }

        return map;
    }


    public static void main(String[] args) {
        String test = "akkadbakkad";

        CountCharacter ob = new CountCharacter();
        System.out.println(ob.countChar(test));
    }
}
