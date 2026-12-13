class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> mpp = new HashMap<>();
        int l = 0;
        int r = 0;
        int n = s.length();
        int ans = 0;

        while (r < n) {
            char curr = s.charAt(r);
            if (mpp.containsKey(curr)) {
                l = Math.max(mpp.get(curr) + 1, l);
            }
            ans = Math.max(r - l + 1, ans);
            mpp.put(curr, r);
            r++;
        }

        return ans;
    }
}