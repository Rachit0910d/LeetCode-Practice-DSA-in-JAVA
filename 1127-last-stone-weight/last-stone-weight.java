class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < stones.length; i++) {
            maxHeap.offer(stones[i]);
        }

        while(!maxHeap.isEmpty()){
            int w1 = maxHeap.poll();

            if(maxHeap.isEmpty()){
                return w1;
            }

            int w2 = maxHeap.poll();

            if(w1-w2 == 0){
                continue;
            } else{
                maxHeap.offer(Math.abs(w1-w2));
            }
        }

        return 0;
    }
}