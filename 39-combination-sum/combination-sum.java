class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> diary = new ArrayList<>();

        return AllCombosSum(candidates, target, 0, diary, ans, 0);
    }

    public List<List<Integer>> AllCombosSum(int[] candidates, int target, int i, List<Integer> diary,
            List<List<Integer>> ans, int sum) {
        if (i == candidates.length) {
            if (sum == target)
                ans.add(new ArrayList<>(diary));
            return ans;
        }

        AllCombosSum(candidates, target, i+1, diary, ans, sum);

        if(sum + candidates[i] <= target){
            diary.add(candidates[i]);
            sum += candidates[i];

            AllCombosSum(candidates, target, i, diary, ans, sum);

            sum -= candidates[i];
            diary.remove(diary.size() - 1);
        }


        return ans;
    }
}