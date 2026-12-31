class Solution {
     public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            ans.add(Integer.MAX_VALUE);
        }

        ans.set(src, 0);

        for (int i = 0; i <= k; i++) {
        ArrayList<Integer> temp = new ArrayList<>(ans);

            for (int j = 0; j < flights.length; j++) {
                int s = flights[j][0];
                int d = flights[j][1];
                int wt = flights[j][2];

                if(ans.get(s) != Integer.MAX_VALUE && temp.get(d) > ans.get(s) + wt){
                    temp.set(d, wt+ ans.get(s));
                }
            }
            ans = temp;
        }

        return ans.get(dst) == Integer.MAX_VALUE ? -1 : ans.get(dst);
    }
}