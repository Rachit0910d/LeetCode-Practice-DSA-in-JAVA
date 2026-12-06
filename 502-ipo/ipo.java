class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int[][] arr = new int[capital.length][2];

        for (int i = 0; i < arr.length; i++) {
            arr[i][0] = capital[i];
            arr[i][1] = profits[i];
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        int idx = 0;

        while (k-- > 0) {
            while (idx < capital.length) {
                if (arr[idx][0] > w) {
                    break;
                }
                maxHeap.offer(arr[idx][1]);
                idx++;
            }

            if (maxHeap.isEmpty())
                return w;

            w += maxHeap.poll();
        }
        return w;
    }
}