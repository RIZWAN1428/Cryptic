package Basics;

import java.util.HashMap;

public class MostFrequent {
    
    public int mostFrequent(int[] numbers)
    {
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<numbers.length; i++)
        {
            int num = numbers[i];
            int count = map.getOrDefault(num, 0);
            map.put(num ,count+1);

        }
        int bestkey=0;
        int bestCount =0;
        for (var entry : map.entrySet())
        {   
            if(entry.getValue() > bestCount)
            {
                bestCount = entry.getValue();
                bestkey = entry.getKey();
            }
        }
       
        return bestkey; 
    }

    public static void main(String[] args) {
        int[] array = {2,2,3,3,3,41,4,7,9};

        MostFrequent ob = new MostFrequent();
        System.out.println(ob.mostFrequent(array));
    }
}


// O(n) time (two sequential loops), O(n) space (the map).