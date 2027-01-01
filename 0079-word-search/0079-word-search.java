class Solution {
    public boolean exist(char[][] board, String word) {
        char[] wordArray = word.toCharArray();
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == wordArray[0] && wordSearch(board, wordArray, i, j, 0, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    boolean wordSearch(char[][] board, char[] wordArray, int i, int j, int start, boolean[][] visited) {
        if (start == wordArray.length) {
            return true;
        }

        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != wordArray[start]) {
            return false;
        }

        if (visited[i][j]) {
            return false;
        }
        char ch = board[i][j];
        board[i][j] = '*';
        visited[i][j] = true;
        boolean result = wordSearch(board, wordArray, i + 1, j, start + 1, visited) ||
                wordSearch(board, wordArray, i - 1, j, start + 1, visited) ||
                wordSearch(board, wordArray, i, j + 1, start + 1, visited) ||
                wordSearch(board, wordArray, i, j - 1, start + 1, visited);
        board[i][j] = ch;
        visited[i][j] = false;

        return result;

    }
}