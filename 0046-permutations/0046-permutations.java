class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean isVisited[] = new boolean[nums.length];
        permutations(result, new ArrayList<>(), nums, isVisited);

        return result;
    }

    void permutations(List<List<Integer>> result, List<Integer> temp, int[] nums, boolean isVisited[]) {

        if (temp.size() == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (isVisited[i]) {
                continue;
            }

            temp.add(nums[i]);
            isVisited[i] = true;

            permutations(result, temp, nums, isVisited);

            temp.remove(temp.size() - 1);
            isVisited[i] = false;

        }

    }
}