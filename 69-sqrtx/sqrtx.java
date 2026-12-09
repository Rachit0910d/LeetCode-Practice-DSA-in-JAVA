class Solution {
    public int mySqrt(int x) {
        return sqrt(x, 0, x);
    }

    public int sqrt(int n, int l, int h){
        if(l > h){
            return h;
        }

        int guess = l + (h - l)/2;

        if((long)guess*guess == n){
            return guess;
        } else if((long)guess*guess < n){
            return sqrt(n, guess+1, h);
        }
        return sqrt(n, l, guess-1);
    }
    }
