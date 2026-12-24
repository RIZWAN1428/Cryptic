package Basics;

public class SumAll {
    public int sumsup(int[] numbers)
    {
        int totalSum = 0;
        for(int i=0; i<numbers.length; i++)
        {
            totalSum = totalSum + numbers[i];
        }

        return totalSum;
    }

    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};

        SumAll ob = new SumAll();
        System.out.println(ob.sumsup(array));
    }
}


// Time:- O(n)
// Space :- O(1)