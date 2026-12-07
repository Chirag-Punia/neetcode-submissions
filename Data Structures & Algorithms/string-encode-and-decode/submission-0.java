class Solution {

    public String encode(List<String> strs) {
        StringBuilder ans = new StringBuilder();
        for(String s : strs){
            int n = s.length();
            ans.append(n).append('#').append(s);
        }
        return ans.toString();
    }

  public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int k = i;
            while (str.charAt(k) != '#') {
                k++;
            }

            int num = Integer.parseInt(str.substring(i, k));
            int start = k + 1;
            int end = start + num;

            StringBuilder a = new StringBuilder();
            for (int j = start; j < end; j++) {
                a.append(str.charAt(j));
            }

            ans.add(a.toString());
            i = end;
        }

        return ans;
    }
}
