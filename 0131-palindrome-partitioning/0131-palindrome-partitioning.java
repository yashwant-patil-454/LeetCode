class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();

        findSubString(result, new ArrayList<>(), 0, s);

        return result;
    }

    void findSubString(List<List<String>> result, List<String> temp, int start, String s) {

        if (start == s.length()) {

            result.add(new ArrayList<>(temp));

            return;
        }
        for (int i = start; i < s.length(); i++) {

            String str = s.substring(start, i + 1);

            if (isPalindrome(str)) {

                temp.add(str);

                findSubString(result, temp, i + 1, s);

                temp.remove(temp.size() - 1);
            }
        }
    }

    boolean isPalindrome(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}