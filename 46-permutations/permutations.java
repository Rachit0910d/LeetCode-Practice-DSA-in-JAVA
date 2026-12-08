class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> diary = new ArrayList<>();

        return AllPermuteCombos(nums, 0, nums.length, diary, ans);
    }

    public List<List<Integer>> AllPermuteCombos(int[] nums, int i, int n, List<Integer> diary, List<List<Integer>> ans){
        if(i == n){
            ans.add(new ArrayList<>(diary));
            return ans;
        }

        for (int j = 0; j < n; j++) {
            if(diary.contains(nums[j])){
                continue;
            }
            diary.add(nums[j]);
            AllPermuteCombos(nums, i+1, n, diary, ans);
            diary.remove(diary.size() - 1);
        }
        return ans;
    }
}