class Solution {
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> free = new HashMap<>();

        for (int i = 0; i < tasks.length; i++) {
            map.put(tasks[i], map.getOrDefault(tasks[i], 0) + 1);
            free.put(tasks[i], 1);
        }

        PriorityQueue<Pair<Integer, Character>> maxHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.first, a.first));

        while (!map.isEmpty()) {
            Character ch = map.keySet().iterator().next();
            int freq = map.remove(ch);
            maxHeap.offer(new Pair<>(freq, ch));
        }

        int seat = 1;

        while (!maxHeap.isEmpty()) {
            ArrayList<Pair<Integer, Character>> pulled = new ArrayList<>();

            while (!maxHeap.isEmpty()) {
                Pair<Integer, Character> curr = maxHeap.poll();

                if (free.get(curr.second) <= seat) {
                    if (curr.first > 1) {
                        maxHeap.offer(new Pair<>(--curr.first, curr.second));
                    }
                    free.put(curr.second, seat + n + 1);
                    break;
                } else {
                    pulled.add(new Pair<>(curr.first, curr.second));
                }
            }

            for (int i = 0; i < pulled.size(); i++) {
                Pair<Integer, Character> pair = pulled.get(i);
                maxHeap.offer(new Pair<>(pair.first, pair.second));
            }
            seat++;
        }
        return seat - 1;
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