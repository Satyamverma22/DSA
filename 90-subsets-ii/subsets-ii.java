class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums); // Sort to bring duplicates together

        backtrack(nums, 0, new ArrayList<>(), result);

        return result;
    }

    void backtrack(int[] nums, int index, List<Integer> current,
                   List<List<Integer>> result) {

        // Store current subset
        result.add(new ArrayList<>(current));

        for(int i = index; i < nums.length; i++) {

            // Skip duplicate elements at the same recursion level
            if(i > index && nums[i] == nums[i - 1]) {
                continue;
            }

            // Choose
            current.add(nums[i]);

            // Explore
            backtrack(nums, i + 1, current, result);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}