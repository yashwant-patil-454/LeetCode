class Solution {
    public boolean exist(char[][] board, String word) {
        char[] wordArray = word.toCharArray();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == wordArray[0] && wordSearch(board, wordArray, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean wordSearch(char[][] board, char[] wordArray, int i, int j, int start) {
        if (start == wordArray.length) {
            return true;
        }

        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != wordArray[start]) {
            return false;
        }
        char ch = board[i][j];
        board[i][j] = '*';
        boolean result = wordSearch(board, wordArray, i + 1, j, start + 1) ||
                wordSearch(board, wordArray, i - 1, j, start + 1) ||
                wordSearch(board, wordArray, i, j + 1, start + 1) ||
                wordSearch(board, wordArray, i, j - 1, start + 1);
        board[i][j] = ch;
        return result;

    }
}