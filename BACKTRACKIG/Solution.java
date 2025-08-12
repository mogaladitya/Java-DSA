public class Solution {

    public static boolean isSafe(char board[][], int row, int col){

        for(int i=row-1; i>=0; i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
            if(board[i][j] == 'Q'){
                return false;
            }
        }


        return true;
    }

    public static void nQueen(char board[][], int row){
        
        if(row == board.length){
            printBoard(board);
            return; 

        }
        for(int j=0; j<board.length; j++){

            if(isSafe(board, row, j)){
                board[row][j] = 'Q';
                nQueen(board, row+1);
                board[row][j] = '.';
            }

        }

    }

    public static void printBoard(char board[][]){

        int n = board.length;

        System.out.println("_____________________________");
            
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print( " " + board[i][j]);

            }
            System.out.println();
        }
            
    }

    

    public static void main(String[] args) {
        
        int n=10; 
        char board[][] = new char[n][n];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j] = '.';
            }
        }

        nQueen(board, 0);


    }
}