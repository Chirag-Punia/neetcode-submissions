class Solution {
    public boolean isHappy(int n) {
        if (n == 1) return true;
        int sum = 0;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        while(true){
            int digit = n % 10;
            sum = sum + digit * digit;
            n = n / 10;
            if(n == 0){
                if(sum == 1)return true;
                if(mpp.get(sum) != null)return false;
                n = sum;
                mpp.put(sum, 0);
                sum = 0;
            }
        }
    }
}
