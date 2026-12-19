class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder builder = new StringBuilder();
        for (String str : words) {
            builder.append(str);
            if (builder.toString().length() == s.length() && builder.toString().equals(s)) {
                return true;
            } else if (builder.toString().length() > s.length()) {
                return false;

            }
        }
        return false;
    }
}