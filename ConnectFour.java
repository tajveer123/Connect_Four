import java.util.Scanner;

public class ConnectFour {

    static final int ROWS = 6;
    static final int COLS = 7;
    static final char EMPTY = '.';
    static final char RED = 'R';
    static final char YELLOW = 'Y';

    static char[][] board = new char[ROWS][COLS];

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        initializeBoard();

        char currentPlayer = RED;
        boolean gameOver = false;

        while (!gameOver) {
            printBoard();

            System.out.println(currentPlayer + "'s turn.");
            System.out.print("Choose a column 0 to 6: ");

            int col = input.nextInt();

            if (isValidColumn(col)) {
                int row = dropPiece(col, currentPlayer);

                if (hasWon(row, col, currentPlayer)) {
                    printBoard();
                    System.out.println(currentPlayer + " wins!");
                    gameOver = true;
                } else if (isBoardFull()) {
                    printBoard();
                    System.out.println("Tie game!");
                    gameOver = true;
                } else {
                    currentPlayer = opposite(currentPlayer);
                }
            } else {
                System.out.println("Invalid column. Try again.");
            }
        }

        input.close();
    }

    static void initializeBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = EMPTY;
            }
        }
    }

    static void printBoard() {
        System.out.println();

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                System.out.print(board[r][c] + " ");
            }

            System.out.println();
        }

        System.out.println("0 1 2 3 4 5 6");
        System.out.println();
    }

    static boolean isValidColumn(int col) {
        boolean valid = false;

        if (col >= 0 && col < COLS && board[0][col] == EMPTY) {
            valid = true;
        }

        return valid;
    }

    static int dropPiece(int col, char player) {
        int placedRow = -1;

        for (int r = ROWS - 1; r >= 0 && placedRow == -1; r--) {
            if (board[r][col] == EMPTY) {
                board[r][col] = player;
                placedRow = r;
            }
        }

        return placedRow;
    }

    static boolean hasWon(int row, int col, char player) {
        boolean won = false;

        if (countDirection(row, col, 0, 1, player) +
            countDirection(row, col, 0, -1, player) - 1 >= 4) {
            won = true;
        } else if (countDirection(row, col, 1, 0, player) +
                   countDirection(row, col, -1, 0, player) - 1 >= 4) {
            won = true;
        } else if (countDirection(row, col, 1, 1, player) +
                   countDirection(row, col, -1, -1, player) - 1 >= 4) {
            won = true;
        } else if (countDirection(row, col, 1, -1, player) +
                   countDirection(row, col, -1, 1, player) - 1 >= 4) {
            won = true;
        }

        return won;
    }

    static int countDirection(int row, int col, int dr, int dc, char player) {
        int count = 0;

        int r = row;
        int c = col;

        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && board[r][c] == player) {
            count++;
            r += dr;
            c += dc;
        }

        return count;
    }

    static boolean isBoardFull() {
        boolean full = true;

        for (int c = 0; c < COLS && full; c++) {
            if (board[0][c] == EMPTY) {
                full = false;
            }
        }

        return full;
    }

    static char opposite(char player) {
        char result = YELLOW;

        if (player == YELLOW) {
            result = RED;
        }

        return result;
    }
}