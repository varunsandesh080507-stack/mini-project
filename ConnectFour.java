import java.util.Scanner;

public class ConnectFour {

    static final int ROWS = 6;
    static final int COLS = 7;
    static char[][] board = new char[ROWS][COLS];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char playAgain;

        do {
            initializeBoard();
            char currentPlayer = 'X';
            boolean gameOver = false;

            while (!gameOver) {
                displayBoard();

                int column;

                while (true) {
                    System.out.print("Player " + currentPlayer + ", enter column (1-7): ");
                    column = sc.nextInt() - 1;

                    if (column < 0 || column >= COLS) {
                        System.out.println("Invalid column! Try again.");
                    } else if (board[0][column] != ' ') {
                        System.out.println("Column is full! Choose another.");
                    } else {
                        break;
                    }
                }

                int row = dropPiece(column, currentPlayer);

                if (checkWin(row, column, currentPlayer)) {
                    displayBoard();
                    System.out.println("Player " + currentPlayer + " Wins!");
                    gameOver = true;
                } else if (isBoardFull()) {
                    displayBoard();
                    System.out.println("Game Draw!");
                    gameOver = true;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("Play Again? (Y/N): ");
            playAgain = sc.next().toUpperCase().charAt(0);

        } while (playAgain == 'Y');

        System.out.println("Thanks for Playing!");
        sc.close();
    }

    static void initializeBoard() {
        for (int i = 0; i < ROWS; i++)
            for (int j = 0; j < COLS; j++)
                board[i][j] = ' ';
    }

    static void displayBoard() {
        System.out.println();
        for (int i = 0; i < ROWS; i++) {
            System.out.print("|");
            for (int j = 0; j < COLS; j++)
                System.out.print(board[i][j] + "|");
            System.out.println();
        }
        System.out.println("-----------------");
        System.out.println(" 1 2 3 4 5 6 7\n");
    }

    static int dropPiece(int column, char player) {
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][column] == ' ') {
                board[i][column] = player;
                return i;
            }
        }
        return -1;
    }

    static boolean checkWin(int row, int col, char player) {
        int count = 0;
        for (int j = 0; j < COLS; j++) {
            count = (board[row][j] == player) ? count + 1 : 0;
            if (count == 4) return true;
        }

        count = 0;
        for (int i = 0; i < ROWS; i++) {
            count = (board[i][col] == player) ? count + 1 : 0;
            if (count == 4) return true;
        }

        int r = row, c = col;
        while (r > 0 && c > 0) { r--; c--; }
        count = 0;
        while (r < ROWS && c < COLS) {
            count = (board[r][c] == player) ? count + 1 : 0;
            if (count == 4) return true;
            r++; c++;
        }

        r = row; c = col;
        while (r < ROWS - 1 && c > 0) { r++; c--; }
        count = 0;
        while (r >= 0 && c < COLS) {
            count = (board[r][c] == player) ? count + 1 : 0;
            if (count == 4) return true;
            r--; c++;
        }

        return false;
    }

    static boolean isBoardFull() {
        for (int j = 0; j < COLS; j++)
            if (board[0][j] == ' ') return false;
        return true;
    }
}
