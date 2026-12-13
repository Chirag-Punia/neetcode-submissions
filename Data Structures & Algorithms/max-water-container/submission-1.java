class Solution {
    public int maxArea(int[] heights) {
        int ans = Integer.MIN_VALUE;
        int l = 0;
        int r = heights.length - 1;
        while(l < r){
            ans = Math.max((r-l) * Math.min(heights[r] , heights[l]),ans);
            if(heights[l] >= heights[r])r--;
            else l++;
        }
        return ans;
    }
}
