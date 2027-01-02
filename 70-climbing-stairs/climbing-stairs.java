class Solution {
    public int climbStairs(int n) {
        
        int n1 = 1;
        int n2 = 1;

        for(int i = n-2; i >= 0; i--){
            int c = n1 + n2;

            n2 = n1;
            n1 = c;
        }

        return n1;
    }

}