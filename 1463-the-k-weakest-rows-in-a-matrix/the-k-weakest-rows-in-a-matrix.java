class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        PriorityQueue<Pair<Integer, Integer>> maxHeap = new PriorityQueue<>((a, b) -> {
            if (a.first != b.first) {
                return Integer.compare(b.first, a.first);
            }
            return Integer.compare(b.second, a.second);
        });

        for (int i = 0; i < k; i++) {
            int count = onesCount(mat, i);
            maxHeap.offer(new Pair<>(count, i));
        }

        for (int i = k; i < mat.length; i++) {
            int count = onesCount(mat, i);
            if (count < maxHeap.peek().first || (count == maxHeap.peek().first && i < maxHeap.peek().second)) {
                maxHeap.poll();
                maxHeap.offer(new Pair<>(count, i));
            }
        }

        int[] ans = new int[k];
        int i = k-1;
        while (!maxHeap.isEmpty()) {
            ans[i] = maxHeap.poll().second;
            i--;
        }

        return ans;
    }

    private int onesCount(int[][] arr, int row) {
        int count = 0;
        for (int i = 0; i < arr[row].length; i++) {
            if (arr[row][i] == 1) {
                count++;
            }
        }
        return count;
    }
}

public class Pair<X, Y> {
    X first;
    Y second;

    Pair(X a, Y b){
        first = a;
        second = b;
    }
}