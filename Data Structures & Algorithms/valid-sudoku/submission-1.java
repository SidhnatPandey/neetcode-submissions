class Solution {
    public boolean isValidSudoku(char[][] board) {
        // Fix: Increment by 1 (i++) to check all 9 rows and columns
        for (int i = 0; i < 9; i++) {
            if (!checkValidRow(board[i]) || !checkValidCol(board, i)) {
                return false;
            }
        }
        
        // Check all nine 3x3 sub-boxes
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                if (!isValidMatrix(board, i, j)) {
                    return false;
                }
            }
        }
        
        return true;
    }

    public boolean isValidMatrix(char[][] board, int row, int col) {
        Set<Character> st = new HashSet<>();
        for (int i = row; i < row + 3; i++) {
            for (int j = col; j < col + 3; j++) {
                char ch = board[i][j];
                if (ch != '.' && !st.add(ch)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkValidRow(char[] row) {
        Set<Character> st = new HashSet<>();
        for (char ch : row) {
            if (ch != '.' && !st.add(ch)) {
                return false;
            }
        }
        return true;
    }

    public boolean checkValidCol(char[][] board, int idx) {
        Set<Character> st = new HashSet<>();
        for (int i = 0; i < 9; i++) {
            char ch = board[i][idx];
            if (ch != '.' && !st.add(ch)) {
                return false;
            }
        }
        return true;
    }
}