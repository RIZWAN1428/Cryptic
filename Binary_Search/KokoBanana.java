package Binary_Search;

public class KokoBanana {
    public int minEatingSpeed(int[] piles, int h) {
        
        int left = 1;
        int right = piles[0];
        
        for(int i=0; i<piles.length; i++)
        {
            if(right < piles[i])
                right = piles[i];
        }
        int answer = right; 
        while (left <= right) {
            int mid = (left + right) / 2;
        
            if(hoursNeeded(piles, mid) <= h)
            {
                answer = mid;  
                right = mid - 1;
            } else {
                left = mid + 1;
            }
                
        }

        return answer;

    }

    long hoursNeeded(int[] piles, int k) {
    long hours = 0;
    for (int pile : piles) {
        int count = pile / k;
        if( pile%k !=0) count++;
        hours += count;
    }
    return hours;
    }
}

// O(n · log(maxPile)) — log(max) binary-search steps, each doing an O(n) hours calculation. Space O(1)
