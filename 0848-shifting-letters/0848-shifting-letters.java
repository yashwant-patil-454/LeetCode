class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] arr = s.toCharArray();

        int totalShift = 0;

        for (int i = shifts.length - 1; i >= 0; i--) {

            totalShift = (totalShift + shifts[i] % 26) % 26;

            int value = arr[i] - 'a';

            value = (value + totalShift) % 26;

            arr[i] = (char) (value + 'a');
        }

        return new String(arr);
    }
}