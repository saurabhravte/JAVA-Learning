//  Surrounded Regions Problem

class Solution {
    int m, n;
    boolean[][] safe;

    void markSafe(char[][] board, int r, int c) {
        if (r < 0 || c < 0 || r >= m || c >= n) return;
        if (board[r][c] != 'O' || safe[r][c]) return;

        safe[r][c] = true;

        markSafe(board, r + 1, c);
        markSafe(board, r - 1, c);
        markSafe(board, r, c + 1);
        markSafe(board, r, c - 1);
    }

    public void solve(char[][] board) {
        m = board.length;
        n = board[0].length;
        safe = new boolean[m][n];

        for (int r = 0; r < m; r++) {
            if (board[r][0] == 'O') markSafe(board, r, 0);
            if (board[r][n - 1] == 'O') markSafe(board, r, n - 1);
        }

        for (int c = 0; c < n; c++) {
            if (board[0][c] == 'O') markSafe(board, 0, c);
            if (board[m - 1][c] == 'O') markSafe(board, m - 1, c);
        }

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O' && !safe[r][c]) {
                    board[r][c] = 'X';
                }
            }
        }
    }
}