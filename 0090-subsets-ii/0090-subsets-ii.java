class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Set<List<Integer>> result = new HashSet<>();
        Arrays.sort(nums);
        findSubSet(result, 0, new ArrayList<>(), nums);

        return new ArrayList<>(result);
    }

    void findSubSet(Set<List<Integer>> result, int start, List<Integer> temp, int[] nums) {

        result.add(new ArrayList<>(temp));

        if (start == nums.length) {
            return;
        }

        for (int i = start; i < nums.length; i++) {
            temp.add(nums[i]);

            findSubSet(result, i + 1, temp, nums);

            temp.remove(temp.size() - 1);
        }
    }
}