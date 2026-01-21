import java.util.Scanner;

/**
 * Command Line Tic Tac Toe Game
 * Two players: X and O
 * Board size: 3x3
 */
public class TicTacToe {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain;

        System.out.println("=== TIC TAC TOE GAME ===");
        System.out.println("How to Play:");
        System.out.println("Enter row and column numbers (0, 1, or 2)");
        System.out.println("Example: 1 2");
        System.out.println("=======================");

        do {
            initializeBoard();
            char currentPlayer = 'X';
            boolean gameOver = false;

            while (!gameOver) {
                printBoard();
                System.out.println("Player " + currentPlayer + "'s turn");

                int row, col;
                while (true) {
                    System.out.print("Enter row and column: ");
                    row = sc.nextInt();
                    col = sc.nextInt();

                    if (isValidMove(row, col)) {
                        board[row][col] = currentPlayer;
                        break;
                    } else {
                        System.out.println("Invalid move! Try again.");
                    }
                }

                if (checkWinner(currentPlayer)) {
                    printBoard();
                    System.out.println("🎉 Player " + currentPlayer + " wins!");
                    gameOver = true;
                } else if (isBoardFull()) {
                    printBoard();
                    System.out.println("🤝 It's a draw!");
                    gameOver = true;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }

            System.out.print("Play again? (yes/no): ");
            playAgain = sc.next().equalsIgnoreCase("yes");

        } while (playAgain);

        System.out.println("Thanks for playing!");
        sc.close();
    }

    // Initialize empty board
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Print board
    static void printBoard() {
        System.out.println("\n  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println(" ---+---+---");
        }
        System.out.println();
    }

    // Validate move
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == ' ';
    }

    // Check winner
    static boolean checkWinner(char player) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player &&
                 board[i][1] == player &&
                 board[i][2] == player) ||

                (board[0][i] == player &&
                 board[1][i] == player &&
                 board[2][i] == player)) {
                return true;
            }
        }

        return (board[0][0] == player &&
                board[1][1] == player &&
                board[2][2] == player) ||

               (board[0][2] == player &&
                board[1][1] == player &&
                board[2][0] == player);
    }

    // Check draw
    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }
}
