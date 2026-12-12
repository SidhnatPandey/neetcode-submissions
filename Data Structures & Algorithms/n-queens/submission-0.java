class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        StringBuilder[] board = new StringBuilder[n];
        for (int i = 0; i < n; i++) {
            board[i] = new StringBuilder(".".repeat(n));
        }
        solve(0, board, ans, n);
        return ans;
    }

    private void solve(int c, StringBuilder[] board, List<List<String>> ans, int n) {
        if (c == n) {
            List<String> temp = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                temp.add(board[i].toString());
            }
            ans.add(temp);
            return;
        }
        for (int r = 0; r < n; r++) {
            if (isSafe(r,c, board, n)) {
                board[r].setCharAt(c, 'Q');
                solve(c+1, board, ans, n);
                board[r].setCharAt(c, '.');
            }
        }
    }

    private boolean isSafe(int r, int c, StringBuilder[] board, int n) {
        int dr = r, dc = c;
        while (r >= 0 && c >= 0) {
            if (board[r].charAt(c) == 'Q') return false;
            r--;
            c--;
        }
        c = dc;
        r = dr;
        while (c >= 0) {
            if (board[r].charAt(c) == 'Q') return false;
            c--;
        }
        c = dc;
        r = dr;
        while (r < n && c >= 0) {
            if (board[r].charAt(c) == 'Q') return false;
            r++;
            c--;
        }
        return true;
    }
}
