
class Solution {
    class pair<T, V> {
        T first;
        V second;

        pair(T first, V second) {
            this.first = first;
            this.second = second;
        }
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashMap<String, Integer> map = new HashMap<>();

        for (int i = 0; i < wordList.size(); i++) {
            map.put(wordList.get(i), 1);
        }

        if (!map.containsKey(endWord)) {
            return 0;
        }

        Queue<pair<String, Integer>> queue = new LinkedList<>();
        queue.offer(new pair<>(beginWord, 1));

        map.remove(beginWord);

        while (!queue.isEmpty()) {
            pair<String, Integer> curr = queue.poll();

            String s = curr.first;
            int val = curr.second;

            if (s.equals(endWord))
                return val;

            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);

                for (int j = 97; j <= 122; j++) {
                    if (c == j)
                        continue;

                    StringBuilder sb = new StringBuilder(s);
                    sb.setCharAt(i, (char) j);

                    String newWord = sb.toString();

                    if (map.containsKey(newWord)) {
                        queue.offer(new pair<>(newWord, val + 1));
                        map.remove(newWord);
                    }
                }
            }
        }

        return 0;
    }
}
