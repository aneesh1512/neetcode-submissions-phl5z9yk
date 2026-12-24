class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        for(int i = 0; i < 9; i++){
            Set<Character> setC = new HashSet<>();
            Set<Character> setR = new HashSet<>(); 
            for(int j  = 0; j < 9; j++){
                if(setC.contains(board[i][j])){
                    return false;
                }else{
                    if(board[i][j] != '.')
                        setC.add(board[i][j]);
                }

                
                if(setR.contains(board[j][i])){
                    return false;
                }else{
                    if(board[j][i] != '.')
                        setR.add(board[j][i]);
                }
            }
        setC.clear();
        setR.clear();
        }

        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                if(!checkSmallSudoko(board,i*3, j*3))
                    return false;
            }
        }

        return true;
    }

    private boolean checkSmallSudoko(char[][] board, int i, int j){
        Set<Character> set = new HashSet<>();
        for(int si = i; si < i+3; si++){
            for(int sj = j; sj < j+3; sj++){  
                if(set.contains(board[si][sj])){
                    return false;
                }else{
                    if(board[si][sj] != '.')
                        set.add(board[si][sj]);
                }
            }   
        }
        return true;
    }








}
