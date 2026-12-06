class KthLargest {

    public PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    public int k;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        for(int i = 0 ;i < nums.length; i++){
            add(nums[i]);
        }
        
    }
    
    public int add(int val) {
        int currentSize = minHeap.size();
        if(currentSize == 0 || currentSize < k){
            minHeap.offer(val);
            return minHeap.peek();
        }
        int min = minHeap.peek();
        if (min < val){
            minHeap.poll();
            minHeap.offer(val);
        }
        return minHeap.peek();
    }
}
