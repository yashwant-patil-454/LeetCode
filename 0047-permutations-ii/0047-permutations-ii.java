class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();

        Arrays.sort(nums);

        boolean[] unique = new boolean[nums.length];

        uniquePermute(result, new ArrayList<>(), unique, nums);

        return new ArrayList<>(result);
    }

    void uniquePermute(Set<List<Integer>> result, List<Integer> list, boolean[] unique, int[] nums) {

        if (list.size() == nums.length) {

            result.add(new ArrayList<>(list));

            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (unique[i]) {
                continue;
            }

            //  if (i > 0 &&
            //         nums[i] == nums[i - 1] &&
            //       !used[i - 1]) {

            // continue;
            //    }

            list.add(nums[i]);
            unique[i] = true;

            uniquePermute(result, list, unique, nums);

            list.remove(list.size() - 1);
            unique[i] = false;
        }
    }
}