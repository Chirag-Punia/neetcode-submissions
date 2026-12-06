class KthLargest {

    public PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    public int k;
    public ArrayList<Integer> arr;
    public KthLargest(int k, int[] nums) {
        for(int i = 0 ;i < nums.length; i++){
            maxHeap.offer(nums[i]);
        }
        this.k = k;
    }
    
    public int add(int val) {
        maxHeap.offer(val);
        arr = new ArrayList<>();
        int a = 0;
        for(int i = 0; i< k; i++){
            a = maxHeap.poll();
            arr.add(a);
        }
        for(int i = 0; i < arr.size(); i++){
            maxHeap.offer(arr.get(i));
        }
        arr = new ArrayList<>();
        return a;
    }
}
