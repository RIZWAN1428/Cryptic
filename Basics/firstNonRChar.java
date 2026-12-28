package Basics;

import java.util.HashMap;

public class firstNonRChar {
    
    public char firstNRChar(String s)
    {

        HashMap<Character, Integer> map = new HashMap<>();
        
        for (int i=0; i<s.length(); i++)
        {   
            char c = s.charAt(i);
            int count = map.getOrDefault(c, 0);
            map.put(c, count+1);
           
        }
        for(char c : s.toCharArray())
        {
            if(map.get(c) == 1)
            {
                return c;
            }
        }

        return '_';
    }

    public static void main(String[] args) {
        
        String s  = "aabbccdde";
        firstNonRChar ob = new firstNonRChar();
        char result = ob.firstNRChar(s);
        System.out.print("Non repeating character in string is : " +result);
    }
}
