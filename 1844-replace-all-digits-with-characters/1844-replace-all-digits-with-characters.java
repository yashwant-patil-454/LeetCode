class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        for (int i = 0; i < s.length(); i++) {

            if (i % 2 != 0) {

                char previousChar = sb.charAt(i - 1);

                int x = sb.charAt(i) - '0';

                char shiftedChar = shift(previousChar, x);

                sb.setCharAt(i, shiftedChar);
            }
        }

        return sb.toString();
    }

    private char shift(char c, int x) {
        return (char) (c + x);
    }
}