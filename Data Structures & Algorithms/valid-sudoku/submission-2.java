class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int startRow = 0; startRow < 9; startRow++){
            Set<Character> seen = new HashSet<>();
            for(int startCol = 0; startCol < 9; startCol++){
                char digit = board[startRow][startCol];

                if( digit == '.'){
                    continue;
                }
                if( seen.contains(digit)){
                    return false;
                }
                seen.add(digit);

            }
        }
        for (int startCol = 0; startCol < 9; startCol++){
            Set<Character> seen = new HashSet<>();
            for(int startRow = 0; startRow < 9; startRow++){
                char digit = board[startRow][startCol];

                if( digit == '.'){
                    continue;
                }
                if( seen.contains(digit)){
                    return false;
                }
                seen.add(digit);

            }
        }
        for (int startRow = 0; startRow < 9; startRow+=3){
            for(int startCol = 0; startCol < 9; startCol+=3){
                Set<Character> seen = new HashSet<>();
                for(int row = startRow; row < startRow + 3; row++){
                    for(int col = startCol; col < startCol + 3; col++){
                        char digit = board[row][col];
                        if( digit == '.'){
                            continue;
                        }
                        if( seen.contains(digit)){
                            return false;
                        }
                        seen.add(digit);

                    }
                }

            }
        }
        return true;

        
        
    }
}
