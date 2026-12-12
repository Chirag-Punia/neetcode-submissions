class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> mpp = new HashMap<>();
        for(int i = 0;i< numbers.length ;i++){
            int num = numbers[i];
            int rem = target - num;
            if(mpp.containsKey(rem))return new int[]{mpp.get(rem)+1,i+1};
            mpp.put(num, i);
        }
        return new int[]{0,0};
    }
}
