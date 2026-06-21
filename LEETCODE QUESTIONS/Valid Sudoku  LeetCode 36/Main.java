import java.util.*;
class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] box = new boolean[9][9];
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
               if(board[i][j]=='.'){
                continue;
               }
               int num=board[i][j]-'1';
               int boxIndex=(i/3)*3+(j/3);
               if(row[i][num]){
                return false;
               }
               row[i][num]=true;
               if(col[j][num]){
                return false;
               }
               col[j][num]=true;
               if(box[boxIndex][num]){
                return false;
               }
             box[boxIndex][num]=true;
            }
        }
        return true;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] board = new char[9][9];
        System.out.println("Enter the Sudoku board (9 rows, each containing 9 characters):");
        for (int i = 0; i < 9; i++) {
            String row = sc.next();
            for (int j = 0; j < 9; j++) {
                board[i][j] = row.charAt(j);
            }
        }
        Solution sol = new Solution();
        if (sol.isValidSudoku(board)) {
            System.out.println("Valid Sudoku");
        } else {
            System.out.println("Invalid Sudoku");
        }
    }
}