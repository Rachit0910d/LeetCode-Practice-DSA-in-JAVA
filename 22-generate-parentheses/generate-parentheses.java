class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        StringBuilder s= new StringBuilder();
        return fun(n, 0, 0, s, ans);
    }

    public List<String> fun(int n, int open, int close, StringBuilder temp, List<String> ans){
        if(open == n && close == n){
            ans.add(temp.toString());
            return ans;
        }

        if(open < n){
            temp.append('(');
            fun(n, open+1, close, temp, ans);
            temp.deleteCharAt(temp.length() - 1);
        }

        if(close < open){
            temp.append(')');
            fun(n, open, close+1, temp, ans);
            temp.deleteCharAt(temp.length() - 1);
        }

        return ans;
    }
}