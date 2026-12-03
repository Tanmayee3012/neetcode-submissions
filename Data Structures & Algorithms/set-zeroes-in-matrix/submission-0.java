class Solution {
    public void setZeroes(int[][] matrix) {
        boolean rowZero = false;
        int m = matrix.length; 
        int n = matrix[0].length;
        
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(matrix[i][j] == 0){
                    matrix[0][j] = 0;
                    if(i > 0){
                        matrix[i][0] = 0;
                    } else{
                        rowZero = true;
                    }
                }
            }
        }

        for(int r = 1; r < m; r++){
            for(int c = 1; c < n; c++){
                if(matrix[0][c] == 0 || matrix[r][0] == 0){
                    matrix[r][c] = 0;
                }
            }
        }

        if(matrix[0][0] == 0){
            for(int i = 0; i < m ; i++){
                matrix[i][0] = 0;
            }
        }

        if(rowZero == true){
            for(int i = 0; i < n ; i++){
                matrix[0][i] = 0;
            }
        }
        
    }
}
