class Solution {
    public int secondHighest(String s) {
        char[] chars = s.toCharArray();
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (char ch : chars) {
            if (Character.isDigit(ch)) {
                int number = ch - '0';
                if (number > firstMax) {
                    secondMax = firstMax;
                    firstMax = number;
                } else if (firstMax != number && number > secondMax) {
                    secondMax = number;
                }
            }
        }
        return secondMax == Integer.MIN_VALUE ? -1 : secondMax;
    }
}