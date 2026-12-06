class Solution {
    public String reorganizeString(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        PriorityQueue<Pair<Integer, Character>> maxHeap = new PriorityQueue<>((a, b) -> {
            if (a.first != b.first) {
                return Integer.compare(b.first, a.first);
            }
            return a.second.compareTo(b.second);
        });

        while (!map.isEmpty()) {
            Character ch = map.keySet().iterator().next();
            int freq = map.remove(ch);
            maxHeap.offer(new Pair<>(freq, ch));
        }

        String res = "";
        int i = 0;
        while (!maxHeap.isEmpty()) {
            Pair<Integer, Character> curr = maxHeap.poll();

            if (i == 0 || (!(curr.second.equals(res.charAt(i - 1))) && i > 0)) {
                res += curr.second;
                curr.first--;
                i++;

                if (curr.first > 0) {
                    maxHeap.offer(new Pair<>(curr.first, curr.second));
                }
            } else{
                if(maxHeap.isEmpty()) return "";
                Pair<Integer, Character> pair = maxHeap.poll();

                res += pair.second;
                pair.first--;
                i++;

                if (pair.first > 0) {
                    maxHeap.offer(new Pair<>(pair.first, pair.second));
                }
                maxHeap.offer(new Pair<>(curr.first, curr.second));
            }
        }

        return res;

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