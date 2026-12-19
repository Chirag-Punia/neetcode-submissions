class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int l = 0;
        int r = 0;
        int ans = 0;
        int max_freq = 0;
        HashMap<Character, Integer> mpp = new HashMap<>();
        while(r < n){
            char curr = s.charAt(r);
            mpp.put(curr, mpp.getOrDefault(curr,0) + 1);
            max_freq = Math.max(max_freq, mpp.get(curr));
            int window_len = r - l + 1;
            if(window_len - max_freq > k){
                mpp.put(s.charAt(l), mpp.get(s.charAt(l)) - 1);
                l++;
            }
            ans = Math.max(ans , r - l + 1);
            r++;
        }
        return ans;
    }
}
