class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Integer>[] boxSets = new HashSet[9];
        for (int b = 0; b < 9; b++) {
            boxSets[b] = new HashSet<>();
        }

        for (int i = 0; i < 9; i++) {
            Set<Integer> rowSet = new HashSet<>();
            Set<Integer> colSet = new HashSet<>();

            for (int j = 0; j < 9; j++) {
                char rowChar = board[i][j];
                if (rowChar != '.') {
                    int rowVal = rowChar - '0';
                    if (rowVal < 1 || rowVal > 9 || !rowSet.add(rowVal)) {
                        return false;
                    }
                    int boxIndex = (i / 3) * 3 + (j / 3);
                    if (!boxSets[boxIndex].add(rowVal)) {
                        return false;
                    }
                }

                char colChar = board[j][i];
                if (colChar != '.') {
                    int colVal = colChar - '0';
                    if (colVal < 1 || colVal > 9 || !colSet.add(colVal)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}