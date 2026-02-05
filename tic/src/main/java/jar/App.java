package jar;

import java.util.Scanner;

public class App{

    static char[][] board = new char[3][3];
    static char currentPlayer = 'X';

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        initializeBoard();

        System.out.println("🎮 Welcome to Tic Tac Toe!");
        System.out.println("----------------------------------------");
        printBoard();

        while (true) {
            System.out.println("\nPlayer " + currentPlayer + ", enter your move (row and column: 1-3): ");
            System.out.print("Row: ");
            int row = scanner.nextInt() - 1;
            System.out.print("Column: ");
            int col = scanner.nextInt() - 1;

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Invalid position. Try again.");
                continue;
            }

            if (board[row][col] != '-') {
                System.out.println("Cell already taken! Try a different one.");
                continue;
            }

            board[row][col] = currentPlayer;
            printBoard();

            if (checkWin()) {
                System.out.println("\n🎉 Player " + currentPlayer + " wins!");
                break;
            }

            if (isBoardFull()) {
                System.out.println("\n🤝 It's a draw!");
                break;
            }

            switchPlayer();
        }

        scanner.close();
    }

    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    static void printBoard() {
        System.out.println("\nCurrent Board:");
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(" " + cell + " ");
            }
            System.out.println();
        }
    }

    static void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'Y' : 'X';
    }

    static boolean isBoardFull() {
        for (char[] row : board)
            for (char cell : row)
                if (cell == '-') return false;
        return true;
    }

    static boolean checkWin() {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer &&
                board[i][1] == currentPlayer &&
                board[i][2] == currentPlayer)
                return true;
        }

        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == currentPlayer &&
                board[1][i] == currentPlayer &&
                board[2][i] == currentPlayer)
                return true;
        }

        // Check diagonals
        if (board[0][0] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][2] == currentPlayer)
            return true;

        if (board[0][2] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][0] == currentPlayer)
            return true;

        return false;
    }
}
