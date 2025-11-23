package pgdp.games;

import static pgdp.PinguLib.*;

public class Battleship {

	private static final String WELCOME_MESSAGE = "Welcome to Battleships";
	private static final String PLAY_MESSAGE = "Let's start the game!";
	private static final String WIN_MESSAGE = "Congrats! You won!";
	private static final String LOSE_MESSAGE = "Too bad, you lost!";

	private static final String PRINT_FIRST_LINE = "Your Board:\t\t\tAI Board:";
	private static final String PRINT_SECOND_LINE = "+ a b c d e f g h\t\t+ a b c d e f g h";
	private static final String TABS = "\t\t";

	private static final String PLAYER_BOAT = " ■";
	private static final String BOAT_MISSED = " o";
	private static final String BOAT_HIT = " x";
	private static final String WATER = "  ";

    public static final int EMPTY = 0;
    public static final int BOAT = 1;
    public static final int MISSED = 2;
    public static final int HIT = 3;

	private Player player;
	private AI ai;

	public Battleship(Player player, AI ai) {
		this.player = player;
		this.ai = ai;
	}

	public static void main(String[] args) {
		new Battleship(new Player(), new AI()).game();
	}

	/**
	 * Runs the whole game.
	 */
	public void game() {
		// TODO 7
		System.out.println(WELCOME_MESSAGE);
		int[][] playerBoard = new int[8][8];
		int[][] aiBoard = new int[8][8];

		printBoard(playerBoard, aiBoard);

		player.setBoard(playerBoard);
		player.generatePlayerBoard();
		System.out.println(PLAY_MESSAGE);

		boolean playersTurn = true;

		while (true) {

			if (playersTurn) {
				boolean hit = player.play(aiBoard);
				printBoard(player.getBoard(), aiBoard);
				if (!hit) {
					playersTurn = false;
				}
			} else {
				boolean hit = ai.play(playerBoard);
				printBoard(player.getBoard(), aiBoard);
				if (!hit) {
					playersTurn = true;
				}
			}

			if (!hasShipsLeft(playerBoard)) {
				System.out.println(LOSE_MESSAGE);
				return;
			}
			if (!hasShipsLeft(aiBoard)) {
				System.out.println(WIN_MESSAGE);
				return;
			}
		}
	}

	/**
	 * Checks if there are any ships left.
	 * 
	 * @param board
	 * @return true if at least one ship exists (partially)
	 */
	public boolean hasShipsLeft(int[][] board) {
		// TODO 2
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				if (board[i][j] == 1) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * Prints both boards to the console
	 * 
	 * @param playerBoard
	 * @param aiBoard
	 */
	public static void printBoard(int[][] playerBoard, int[][] aiBoard) {
		// TODO 1

		System.out.println(PRINT_FIRST_LINE);
		System.out.println(PRINT_SECOND_LINE);

		for(int i = 0; i < 8; i++) {
			System.out.println(i + 1);
			for (int j = 0; j < 8; j++) {
				if (playerBoard[i][j] == 0) {
					System.out.println(WATER);
				} else if (playerBoard[i][j] == 1) {
					System.out.println(PLAYER_BOAT);
				} else if (playerBoard[i][j] == 2) {
					System.out.println(BOAT_MISSED);
				} else if (playerBoard[i][j] == 3) {
					System.out.println(BOAT_HIT);
				}
			}
			System.out.println("\t\t" + (i + 1));

			for (int j = 0; j < 8; j++) {
				if (aiBoard[i][j] == 0 || aiBoard[i][j] == 1) {
					System.out.println(WATER);
				} else if (aiBoard[i][j] == 2) {
					System.out.println(BOAT_MISSED);
				} else if (aiBoard[i][j] == 3) {
					System.out.println(BOAT_HIT);
				}
			}
			System.out.println();
		}
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}

	public AI getAi() {
		return ai;
	}

	public void setAi(AI ai) {
		this.ai = ai;
	}
}
