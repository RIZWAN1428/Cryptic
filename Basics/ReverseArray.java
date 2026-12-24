package Basics;

import java.util.Arrays;

public class ReverseArray {
    
    public int[] reverseArr(int[] numbers)
    {
        for(int i=0; i< numbers.length / 2; i++)
        {   
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 -i];
            numbers[numbers.length-1-i] = temp;
        }

        return numbers;
    }
    public static void main(String[] args) {
        int[] array = {1,1,3,220,5};

        ReverseArray ob = new ReverseArray();
        System.out.println(Arrays.toString(ob.reverseArr(array)));
    }
}
