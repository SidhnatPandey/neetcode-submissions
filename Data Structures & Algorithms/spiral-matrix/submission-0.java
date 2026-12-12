class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int stRow = 0, stCol = 0, enRow = m-1, enCol = n-1;
        List<Integer> result = new ArrayList<>();
        while (stRow <= enRow && stCol <= enCol) {
            // print stRow
            for (int i = stCol; i <= enCol; i++) {
                result.add(matrix[stRow][i]);
            }
            stRow++;
            // print enCol
            for (int i = stRow; i <= enRow; i++) {
                result.add(matrix[i][enCol]);
            }
            enCol--;
            // print enRow
            if (stRow <= enRow) {
                for (int i=enCol; i>=stCol; i--) {
                    result.add(matrix[enRow][i]);
                }
                enRow--;
            }
            // print stCol
            if (stCol <= enCol) {
                for (int i = enRow; i >= stRow; i--) {
                    result.add(matrix[i][stCol]);
                }
                stCol++;
            }
        }
        return result;
    }
}