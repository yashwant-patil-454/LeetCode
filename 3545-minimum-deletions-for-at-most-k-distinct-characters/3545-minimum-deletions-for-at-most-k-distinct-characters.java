class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if (map.size() <= k) {
            return 0;
        }

        List<Integer> frequencies = new ArrayList<>(map.values());

        Collections.sort(frequencies);
        int deletions = 0;
        int removeCount = map.size() - k;

        for (int i = 0; i < removeCount; i++) {
            deletions += frequencies.get(i);
        }

        return deletions;
    }
}