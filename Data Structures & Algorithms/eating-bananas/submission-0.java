class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        for (int pile: piles){
            right = Math.max(right, pile);
        }
        
        while (left < right){
            int mid = left + (right - left) / 2;
            long totalHour = 0;
            for (int pile : piles){
                if(pile % mid != 0){
                    totalHour += pile / mid + 1;
                }else{
                    totalHour += pile / mid;
                }
            }
            if (totalHour <= h){
                right = mid;
            }else {
                left = mid + 1;
            }

        }
        return left;
        
    }
}
