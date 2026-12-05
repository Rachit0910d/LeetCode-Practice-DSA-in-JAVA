class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
            ArrayList<Integer> arr = new ArrayList<>();

            for (int i = 0; i < matrix.length; i++) {
                if(matrix[i].length > 0){
                    minHeap.offer(new int[]{matrix[i][0], i, 0});
                }
            }

            while(!minHeap.isEmpty()){
                int[] hp = minHeap.poll();

                int val = hp[0];
                int row = hp[1];
                int col = hp[2];

                arr.add(val);

                if(col + 1 < matrix[0].length){
                    minHeap.offer(new int[]{matrix[row][col+1], row, col+1});
                }
            }

            for(int i = 0; i < arr.size(); i++){
            System.out.println(arr.get(i));

            }

            PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

            for (int i = 0; i < k; i++) {
                maxHeap.offer(arr.get(i));
            }

            for (int i = k; i < arr.size(); i++) {
                if(maxHeap.peek() > arr.get(i)){
                    maxHeap.poll();
                    maxHeap.offer(arr.get(i));
                }
            }

            return maxHeap.peek();    
    }
}