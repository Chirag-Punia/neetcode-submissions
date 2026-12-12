class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i< nums.length; i++){
            set.add(nums[i]);
        }
        int count = 0;
        int ans = Integer.MIN_VALUE;
        for(int num : nums){
            if(set.contains(num - 1))continue;
            else{
                int target = num + 1;
                count = 1;
                while(set.contains(target)){
                    target = target + 1;
                    count++;
                }
                ans = Math.max(ans,count);
            }            
        }
        return Math.max(ans,0);
    }
}
