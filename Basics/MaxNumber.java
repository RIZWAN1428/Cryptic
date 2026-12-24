package Basics;

public class MaxNumber {
    
    public int maxNum(int[] numbers)
    {   
        int max = numbers[0];
        for(int i=1; i<numbers.length; i++)
        {
            if(max <= numbers[i])
            {
                max = numbers[i];
            }
        }
        return max;
    }


    public static void main(String[] args) {
        int[] array = {1,10,3,220,5};

        MaxNumber ob = new MaxNumber();
        System.out.println(ob.maxNum(array));
    }
}

// time comp:- O(n)
// space comp:- O(1)