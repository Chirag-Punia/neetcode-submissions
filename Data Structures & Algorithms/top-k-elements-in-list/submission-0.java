public class Pair{
        int key;
        int value;
        Pair(int key, int value){
            this.key = key;
            this.value = value;
        }
}
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> mpp = new HashMap<>();
        for(int num : nums){
            mpp.put(num, mpp.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.value,a.value));
        mpp.forEach((key, value) -> {
            Pair p = new Pair(key,value);
            pq.offer(p);
        });
        int[] ans = new int[k];
        for(int i = 0; i<k;i++){
            ans[i] = pq.poll().key;
        }
        return ans;
    }
}
