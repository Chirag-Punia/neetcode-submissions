class Solution {
    public HashMap<Integer, Integer> mpp = new HashMap<>(); 
    public int climbStairs(int n) {
        if(n == 0)return 1;
        if(mpp.containsKey(n))return mpp.get(n);
        if(n < 0) return 0;
        int oneStep = climbStairs(n - 1);
        mpp.put(n-1 , oneStep);
        int twoStep = climbStairs(n - 2);
        mpp.put(n-2 , twoStep);
        return oneStep + twoStep;
    }
}
