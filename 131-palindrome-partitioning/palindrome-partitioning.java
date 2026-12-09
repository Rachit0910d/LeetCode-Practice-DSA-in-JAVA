class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> diary = new ArrayList<>();
        return AllStrings(s, 0, ans, diary);
    }

    public List<List<String>> AllStrings(String s, int i, List<List<String>> ans, List<String> diary) {
        if (i == s.length()) {
            ans.add(new ArrayList<>(diary));
            return ans;
        }

        for (int j = i; j < s.length(); j++) {
            String choice = s.substring(i, j + 1);

            if (isStringPalindrome(choice)) {
                diary.add(choice);

                AllStrings(s, j + 1, ans, diary);

                diary.remove(diary.size() - 1);
            }
        }
        return ans;
    }

    public boolean isStringPalindrome(String s){
        int i = 0;
        int j = s.length() - 1;

        while(i <= j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}