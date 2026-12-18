class Solution {
    public boolean isValidSudoku(char[][] board) {

        for (int i = 0; i < 9; i++) {
            Set<Character> seen = new HashSet<>();

            for (int j = 0; j < 9; j++) {

                if (board[i][j] == '.') {
                    continue;
                }

                if (seen.contains(board[i][j])) {
                    return false;
                }

                seen.add(board[i][j]);
            }
        }
        for (int i = 0; i < 9; i++) {
            Set<Character> seen = new HashSet<>();

            for (int j = 0; j < 9; j++) {

                if (board[j][i] == '.') {
                    continue;
                }

                if (seen.contains(board[j][i])) {
                    return false;
                }

                seen.add(board[j][i]);
            }
        }
        for (int r = 0; r < 9; r += 3) {
            for (int c = 0; c < 9; c += 3) {

                Set<Character> seen = new HashSet<>();

                for (int i = r; i < r + 3; i++) {
                    for (int j = c; j < c + 3; j++) {

                        if (board[i][j] == '.') {
                            continue;
                        }

                        if (seen.contains(board[i][j])) {
                            return false;
                        }

                        seen.add(board[i][j]);
                    }
                }
            }
        }

        return true;
    }
}