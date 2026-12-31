class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        combination(result, new ArrayList<>(), candidates, target, 0, 0);
        return result;

    }

    void combination(List<List<Integer>> result, List<Integer> list, int[] candidates, int target, int sum, int start) {
        if (sum == target) {
            result.add(new ArrayList<>(list));
            return;
        }

        // Sum exceeded target
        if (sum > target) {
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            list.add(candidates[i]);

            combination(result, list, candidates, target, sum + candidates[i], i + 1);

            list.remove(list.size() - 1);

        }
    }
}