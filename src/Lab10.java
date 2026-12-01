import java.util.Scanner;

public class Lab10 {

    private static String[][] board = new String[3][3];

    static void main(String[] args) {
        //Vars
        Scanner scan = new Scanner(System.in);
        String player1 = " X ";
        String player2 = " O ";
        String currentPlayer = player1;
        int r = 0;
        int c = 0;
        boolean cont = false;
        boolean gameOver = false;


        //Game
        do {
            clearBoard();
            currentPlayer = player1;
            gameOver = false;
            System.out.println("Welcome to Tic-Tac-Toe Mania!!");


            do {

                do {
                    r = InputHelper.getRangedInt(scan, "Player " + currentPlayer + ", enter row [1-3]: ", 1, 3) - 1;
                    c = InputHelper.getRangedInt(scan, "Player " + currentPlayer + ", enter col [1-3]: ", 1, 3) - 1;

                    if (!isValidMove(r, c)) {
                        System.out.println( "That spot is already taken. Please try again.");
                    }

                } while (!isValidMove(r, c));

                board[r][c] = currentPlayer;
                displayBoard();

                if (isWin(currentPlayer)) {
                    System.out.println("Player " + currentPlayer + " wins!!");
                    gameOver = true;
                } else if (isTie(player1, player2)) {
                    System.out.println("It's a tie.");
                    gameOver = true;
                } else {
                    if (currentPlayer.equals(player1)) {
                        currentPlayer = player2;
                    } else {
                        currentPlayer = player1;
                    }
                }
            } while (!gameOver);

            cont = InputHelper.getYNConfirm(scan, "Would you like to play again? [Y/N]");

        } while (cont);

    }

    //Helper Functions
    private static void clearBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c] = " - ";
            }
        }
    }

    private static void displayBoard() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(board[r][c]);
            }

            System.out.println();
        }
    }

    private static boolean isValidMove(int r, int c) {
        return board[r][c].equals(" - ");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < 3; c++) {
            if (board[0][c].equals(player) && board[1][c].equals(player) && board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < 3; r++) {
            if (board[r][0].equals(player) && board[r][1].equals(player) && board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {
        boolean tLBR = board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player);
        boolean tRBL = board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player);

        return tLBR || tRBL;
    }

    private static boolean isTie(String player1, String player2) {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c].equals(" - ")) {
                    return false;
                }
            }
        }

        return !isWin(player1) && !isWin(player2);
    }
}