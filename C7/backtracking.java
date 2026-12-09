package C7;

import java.util.*;

public class backtracking {
    static int N = 4;

    // left diagonal 
    static int[] Ld = new int[30];

    // right diagonal
    static int[] Rd = new int[30];

    // row array (tracks if queen is already placed in a row)
    static int[] cl = new int[30];

    static void printSolution(int[][] board){
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                System.out.print(" "+ board[i][j]);
            System.out.println();
        }
    }

    static boolean solveNQuitil(int[][] board, int col) {
        if (col >= N)
            return true;

        for (int i = 0; i < N; i++) {
            // check if it's safe to place queen at (i, col)
            if (Ld[i - col + N -1] != 1 && Rd[i + col] != 1 && cl[i] != 1) {

                // place queen 
                board[i][col] = 1;
                Ld[i - col + N -1] = 1;
                Rd[i + col] = 1;
                cl[i] = 1;

                // recur
                if (solveNQuitil(board, col + 1))
                    return true;

                // backtrack 
                board[i][col] = 0;
                Ld[i - col + N -1] = 0;
                Rd[i + col] = 0;
                cl[i] = 0;
            }
        }
        return false;
    }

    static boolean solveNQ() {
        int[][] board = new int[N][N]; 

        if (!solveNQuitil(board, 0)) {
            System.out.println("Solution does not exist");

            return false;
        }

        printSolution(board);
        return true;
    }

    public static void main(String[] args){
        solveNQ();
    }
}
