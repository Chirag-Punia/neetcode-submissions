class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = Integer.MIN_VALUE;
        for(int pile : piles){
            right = Math.max(right, pile);
        }
        while(left < right){
            int mid = left + (right - left) / 2;
            if(canEat(piles, h, mid))right = mid;
            else left = mid + 1;
        }
        return left;
    }
    public boolean canEat(int[] piles , int h, int speed){
        int totalTime = 0;
        int onePassTime = 0;
        for(int j = 0; j< piles.length; j++){
            onePassTime = piles[j] / speed;
            int rem = piles[j] % speed;
            if(rem != 0){
                onePassTime = onePassTime + 1;
            }
            totalTime = totalTime + onePassTime;
            if(totalTime > h)return false;
        }
        return true;
    }
}
