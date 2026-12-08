class Solution {
    public List<String> letterCombinations(String digits) {
        HashMap<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        
        List<String> ans = new ArrayList<>();
        StringBuilder temp = new StringBuilder();
        return AllLetterCombinations(digits, map, ans, temp, 0, digits.length());
    }

    public List<String> AllLetterCombinations(String digits, HashMap<Character, String> map, List<String> ans, StringBuilder temp, int i, int n) {
        if(i == n){
            ans.add(temp.toString());
            return ans;
        }

        String choice = map.get(digits.charAt(i));

        for (int j = 0; j < choice.length(); j++) {
            temp.append(choice.charAt(j));
            AllLetterCombinations(digits, map, ans, temp, i+1, n);
            temp.deleteCharAt(temp.length() - 1);
        }

        return ans;
    }
}