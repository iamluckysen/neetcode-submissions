class Solution {
   public   boolean isValidSudoku(char[][] board) {
        Set<Character> [] row = new Set[9];
        Set<Character> [] col = new Set[9];
        Set<Character> [] box = new Set[9];
        getdefault(row,col,box);

        for(int r=0;r<9;r++){
            for(int c=0;c<9;c++){

                int i= (r/3)*3 + (c/3);

                if(board[r][c]=='.') {
                    continue;
                }
                if(row[r].contains(board[r][c]) ||
                   col[c].contains(board[r][c]) ||
                    box[i].contains(board[r][c])){
                    return false;
                }
                row[r].add(board[r][c]);
                col[c].add(board[r][c]);
                box[i].add(board[r][c]);

            }
        }
        return true;
    }

    public void getdefault(Set<Character>[] row, Set<Character>[] col, Set<Character>[] box) {
            for(int i=0;i<9;i++){
                row[i] = new HashSet<>();
                col[i] = new HashSet<>();
                box[i] = new HashSet<>();
            }
    }

}
