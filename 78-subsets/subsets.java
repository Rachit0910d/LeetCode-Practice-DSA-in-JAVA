class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> diary = new ArrayList<>();

        return AllSubsets(nums, 0, ans, diary);
    }

    public List<List<Integer>> AllSubsets(int[] nums, int i, List<List<Integer>> ans,List<Integer> diary){
        if(i == nums.length){
            if(!ans.contains(diary)){
                ans.add(new ArrayList<>(diary));

            }
            return ans;
        }

        AllSubsets(nums, i+1, ans, diary);

        diary.add(nums[i]);
        AllSubsets(nums, i+1, ans, diary);
        diary.remove(diary.size() - 1);

        return ans;
    }
}