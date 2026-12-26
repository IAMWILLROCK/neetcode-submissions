class Solution {
    public String getGridNumber(int x) {
        if (x >= 0 && x <= 2) {
            return "1";
        } else if (x >= 3 && x <= 5) {
            return "2";
        } else {
            return "3";
        }
    }

    public String getGridCode(int i, int j) {
        return getGridNumber(i) + getGridNumber(j);
    }

    public boolean isValidSudoku(char[][] board) {
        if (board.length != 9 || board[0].length != 9)
            return false;
        Map<Integer, Set<Character>> rowSet = new HashMap<>();
        Map<Integer, Set<Character>> colSet = new HashMap<>();
        Map<String, Set<Character>> gridSet = new HashMap<>();
        int rowLen = board.length;
        int colLen = board[0].length;
        for (int i = 0; i < rowLen; i++) {
            for (int j = 0; j < colLen; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                rowSet.putIfAbsent(i, new HashSet<>());
                colSet.putIfAbsent(j, new HashSet<>());
                gridSet.putIfAbsent(getGridCode(i, j), new HashSet<>());
                if (rowSet.get(i).contains(board[i][j])) {
                    return false;
                }
                if (colSet.get(j).contains(board[i][j])) {
                    return false;
                }
                if (gridSet.get(getGridCode(i, j)).contains(board[i][j])) {
                    return false;
                };
                rowSet.get(i).add(board[i][j]);
                colSet.get(j).add(board[i][j]);
                gridSet.get(getGridCode(i, j)).add(board[i][j]);
            }
        }
        return true;
    }
}
