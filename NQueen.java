public class NQueen {
    static boolean isSafe(int[][] board, int row, int col){
        for(int i=0;i<row;i++){
            if(board[i][col]==1){
                return false;
            }
        }
        
        for(int i=row,j=col;i>=0&&j>=0;i--,j--){
            if(board[i][j]==1){
                return false;
            }
        }

        for(int i=row,j=col;i>=0&&j<col;i--,j++){
            if(board[i][j]==1){
                return false;
            }
        }
        return true;
    }
    static boolean solve(int[][] board, int row,int n){
        if(row==n){
            return true;
        }
        for(int i=0;i<n;i++){
            if(isSafe(board,row,i)){
                board[row][i]=1;

                if(solve(board, row+1, n)){
                    return true;
                }
                board[row][i]=0;
            }
        }
        return false;
    }
    static void print(int[][] board,int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(board[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }


    public static void main(String[] args){
        int n=5;
        int[][] board = new int[n][n];
        if(solve(board, 0, n)){
            print(board, n);
        }
    }
}
