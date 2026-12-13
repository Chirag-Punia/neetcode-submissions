class Solution {
    public class Pair{
        int i;
        int j;
        int k;
        Pair(int i, int j, int k){
            this.i = i;
            this.j = j;
            this.k = k;
        }
    }
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Map<List<Integer>, Boolean> mpp = new HashMap<>();
        Map<Integer, Integer> lookup = new HashMap<>();
        HashSet<Pair> set = new HashSet<>();
        int n = nums.length;
        for(int i = 0; i< n; i++){
            for(int j = i + 1; j< n;j++){
                int rem = (-nums[i] - nums[j]);
                if(lookup.containsKey(rem)){
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[lookup.get(rem)]);
                    
                    Collections.sort(temp);
                    if(mpp.get(temp) == null && !set.contains(new Pair(i,j,lookup.get(rem)))){
                        mpp.put(temp, true);
                        ans.add(temp);
                        set.add(new Pair(i,j,lookup.get(rem)));
                    }
                }
            
            }
            lookup.put(nums[i],i);
        }
        return ans;
    }
}
