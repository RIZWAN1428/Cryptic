package Basics;

public class TargetNumber {

    public int targetNum(int[] numbers, int target)
    {   
        int total = 0;
        for(int i=0; i<numbers.length; i++)
        {
            if( target == numbers[i])
                total++;
        }

        return total;
    }

    public static void main(String[] args) {
        int[] array = {1,1,3,220,5,4,4,4,4,4};

        TargetNumber ob = new TargetNumber();
        System.out.println(ob.targetNum(array, 4));
    }
}