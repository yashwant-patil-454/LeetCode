class Solution {

    int count = 0;
    String answer = "";

    public String getPermutation(int n, int k) {

        boolean isPresent[] = new boolean[n + 1];

        generateSequenece("", n, isPresent, k);

        return answer;
    }

    void generateSequenece(
            String temp,
            int n,
            boolean[] isPresent, int k) {
        if (count >= k) {
            return;
        }

        if (temp.length() == n) {
            count++;

            if (count == k) {
                answer = temp;
            }

            return;
        }

        for (int i = 1; i <= n; i++) {

            if (isPresent[i]) {
                continue;
            }

            isPresent[i] = true;

            generateSequenece(temp + i, n, isPresent, k);

            isPresent[i] = false;

            if (count >= k) {
                return;
            }
        }
    }
}