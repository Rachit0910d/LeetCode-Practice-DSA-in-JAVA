class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Pair<Integer, Integer>> maxHeap = new PriorityQueue<>((a, b) -> {
            if (a.first != b.first)
                return Integer.compare(b.first, a.first);

            return Integer.compare(b.second, a.second);
        });

        for (int i = 0; i < k; i++) {

            int diff = diffFromX(arr[i], x);
            maxHeap.offer(new Pair<>(diff, arr[i]));

        }

        for (int i = k; i < arr.length; i++) {
            int diff = diffFromX(arr[i], x);

            if (diff < maxHeap.peek().first || (diff == maxHeap.peek().first && arr[i] < maxHeap.peek().second)) {
                maxHeap.poll();
                maxHeap.offer(new Pair<>(diff, arr[i]));
            }
        }

        List<Integer> list = new ArrayList<Integer>();

        while (!maxHeap.isEmpty()) {
            list.addFirst(maxHeap.poll().second);
        }

        Collections.sort(list);

        return list;
    }

    private int diffFromX(int elem, int x) {
        return (int) Math.abs((long) elem - x);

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