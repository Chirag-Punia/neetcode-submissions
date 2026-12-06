class Solution {
    public HashMap<Integer, Integer> mpp = new HashMap<>();
    public int helper(int[] cost, int i){
        if(i >= cost.length)return 0; 
        if(mpp.get(i) != null)return mpp.get(i);
        int oneStep_minCost = cost[i] + helper(cost, i+1);
        int twoStep_minCost = cost[i] + helper(cost, i+2);
        int min_cost = Math.min(oneStep_minCost, twoStep_minCost);
        mpp.put(i, min_cost); 
        return min_cost;
    }
    public int minCostClimbingStairs(int[] cost) {
        return Math.min(helper(cost, 0),helper(cost, 1));
    }
}
