class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> mpp = new HashMap<>();
        for(String s : strs){
           char[] chars = s.toCharArray();
           Arrays.sort(chars);
           String key = String.valueOf(chars);
           List<String> arr = mpp.getOrDefault(key, new ArrayList<>());
           arr.add(s);
           mpp.put(key,arr);
        }
        List<List<String>> ans = new ArrayList<>();
        mpp.forEach((key,value) -> {
            ans.add(value);
        });
        return ans;
    }
}
