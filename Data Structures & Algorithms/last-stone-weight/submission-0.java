class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i = 0 ;i < stones.length; i++){
            maxHeap.offer(stones[i]);
        }
        while(maxHeap.size() > 1){
            int largest = maxHeap.poll();
            int secondLargest = maxHeap.poll();
            if(largest > secondLargest ){
                maxHeap.offer(largest - secondLargest);
            }

        }
        return (maxHeap.size() == 1) ? maxHeap.poll() : 0;
    }
}
