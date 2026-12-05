class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack();
        for (int i = 0; i < s.length(); i++) {

            if (!stack.isEmpty() && areConsecutive(stack.peek(), s.charAt(i))) {

                stack.pop();

            } else {

                stack.push(s.charAt(i));
            }

        }
        StringBuilder newStr = new StringBuilder();
        for (char ch : stack) {
            newStr.append(ch);
        }
        return newStr.toString();

    }

    private boolean areConsecutive(char a, char b) {

        return Math.abs(a - b) == 1 ||
                Math.abs(a - b) == 25;
    }
}