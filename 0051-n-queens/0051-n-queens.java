class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for(char[] row:board){
            Arrays.fill(row, '.');
        }

        boolean[] col = new boolean[n];
        boolean[] diag1 = new boolean[2*n];
        boolean[] diag2 = new boolean[2*n];

        backtrack(0 , n, board, col, diag1, diag2, result);
        return result;
    }

    private void backtrack(int r, int n, char[][] board, boolean[] col, boolean[] diag1, boolean[] diag2, List<List<String>> result){
        if(r == n){
            result.add(construct(board));
            return;
        }

        for(int c=0; c<n; c++){
            int d1 = r - c + n;
            int d2 = r + c;

            if(col[c] || diag1[d1] || diag2[d2]){
                continue;
            }

            board[r][c] = 'Q';
            col[c] = diag1[d1] = diag2[d2] = true;

            backtrack(r+1, n, board, col, diag1, diag2, result);

            board[r][c] = '.';
             col[c] = diag1[d1] = diag2[d2] = false;
        }
    }

    private List<String> construct(char[][] board){
        List<String> list = new ArrayList<>();
        for(char[] row: board){
            list.add(new String(row));
        }
        return list;
    }
}