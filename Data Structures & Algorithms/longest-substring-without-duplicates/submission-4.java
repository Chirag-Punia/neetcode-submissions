class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> characterMpp = new HashMap<>();
        int l = 0;
        int r = 0;
        int n = s.length();
        int ans = 0;
        while(r < n){
            char curr = s.charAt(r);
            if(characterMpp.get(curr) != null){
                int old_dup_index = characterMpp.get(curr);
                l = Math.max(l,old_dup_index + 1);
            }
            ans = Math.max(ans, r - l + 1);
            characterMpp.put(curr, r);
            r++;
        }
        return ans;
    }
}
