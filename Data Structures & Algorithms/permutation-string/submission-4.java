class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> mpp = new HashMap<>();
        int[] count = new int[26];
        for(int i = 0; i < s1.length(); i++){
            char curr = s1.charAt(i);
            mpp.put(curr , mpp.getOrDefault(curr,0) + 1);
        }
        int l = 0;
        int n = s2.length();
        int r = 0;
        while(r < n){
            int window_len = r - l + 1;
            char curr = s2.charAt(r);
            count[curr - 'a']++;
            if(window_len > s1.length()){
                count[s2.charAt(l) - 'a']--;
                count[s2.charAt(r) - 'a']--;
                l++;
                continue;
            }
            else if(window_len == s1.length()){
                boolean[] ans = new boolean[1];
                ans[0] = true;
                mpp.forEach((key,value) -> {
                   if(count[key - 'a'] != value)ans[0] = false;
                });
                if(ans[0])return ans[0];
            }
            r++;
        }

        return false;
    }
}
