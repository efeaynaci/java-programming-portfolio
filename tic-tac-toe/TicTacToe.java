import java.util.Scanner;

/** Playable two-player console tic-tac-toe built on {@link TicTacToeGame}. */
public class TicTacToe {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TicTacToeGame game = new TicTacToeGame();
        char player = 'X';

        while (true) {
            game.displayBoard();
            System.out.print("Player " + player + ", enter row and column (0-2): ");
            if (!scanner.hasNextInt()) {
                break;
            }
            int row = scanner.nextInt();
            if (!scanner.hasNextInt()) {
                break;
            }
            int col = scanner.nextInt();

            int turnsBefore = game.numTurns();
            game.playMove(player, row, col);
            if (game.numTurns() == turnsBefore) {
                System.out.println("Invalid move, try again.");
                continue;
            }

            if (game.isWinner(player)) {
                game.displayBoard();
                System.out.println("Player " + player + " wins!");
                break;
            }
            if (game.isTie()) {
                game.displayBoard();
                System.out.println("It's a tie!");
                break;
            }
            player = (player == 'X') ? 'O' : 'X';
        }
        scanner.close();
    }
}
