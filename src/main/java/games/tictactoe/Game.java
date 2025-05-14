/*
 * Released under MIT License
 *
 * Copyright (©) 2025. Daniel Senften
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights to
 * use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to
 * do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 * OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NON INFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 * WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE
 * OR OTHER DEALINGS IN THE SOFTWARE.
 */

package games.tictactoe;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * The Game class serves as the core of the Tic-Tac-Toe game. It manages the overall
 * game flow, including the initialization of players, the game board, and determining
 * the active player for each turn. The class orchestrates interactions between players
 * and the board to ensure the game progresses correctly.
 * <p>
 * Responsibilities of the Game class include:
 * - Initializing the game components such as the board and players.
 * - Managing the sequence of turns for human and computer players.
 * - Evaluating the state of the game, including determining if the game has ended
 * with a winner or in a draw.
 * - Switching between players after each turn.
 * - Processing and validating player moves.
 */
public class Game {

    private Board board;

    private Player humanPlayer;
    private Player computerPlayer;

    private Player currentPlayer;

    /**
     * Initializes the game components, including the game board and the human player.
     * This method sets up a fresh game state by creating a new board instance
     * and a new player instance for the human player, with the symbol 'X'.
     * The current player is also initialized to the human player by default.
     */
    public void initialize() {
        board = new Board();
        humanPlayer = new Player('X');
        currentPlayer = humanPlayer;
    }

    /**
     * Manages the main game loop for a TicTacToe game. During the game, the board is printed after
     * each turn, and players alternate making moves until the game is over. The human player and
     * the computer take turns interacting with the board, with the process governed by the
     * `currentPlayer` variable.
     *
     * The game continues until the `isGameOver` method returns true, which may occur if the board
     * is full or if a player has achieved a winning combination.
     *
     * This method utilizes several helper methods:
     * - `board.printBoard()`: Displays the current state of the game board.
     * - `processHumanTurn()`: Processes the human player's turn.
     * - `switchPlayer()`: Alternates the current player between the human and computer players.
     */
    public void play() {
        System.out.println("Willkommen bei unserem TicTacToe Spiel\n");

        while (!isGameOver()) {
            board.printBoard();

            if (currentPlayer == humanPlayer) {
                processHumanTurn();
            } else {
                // processComputerTurn();
            }

            switchPlayer();
        }
    }

    /**
     * Handles the human player's turn during the game. This method continuously
     * prompts the player to enter a valid position for placing their symbol on the
     * game board. It validates the user's input for compliance with the allowed
     * range (1 to 9) and ensures that the selected position is not already occupied.
     *
     * If the user enters invalid input (e.g., non-integer values or numbers
     * outside the range of 1 to 9), an appropriate error message is displayed, and
     * the user is prompted to try again. The loop only ends once a valid move is
     * successfully placed.
     *
     * The method interacts with the game board to update the internal state and
     * ensures that the player's symbol is placed in the desired unoccupied cell.
     */
    private void processHumanTurn() {
        boolean validMove = false;

        try (Scanner scanner = new Scanner(System.in)) {
            while (!validMove) {
            System.out.print("Bitte eine Zahl [1..9] eingeben: ");

            try {

                int position = scanner.nextInt();
                if (position < 1 || position > 9) {
                    continue;
                }

                validMove = board.placeSymbol(position, humanPlayer.getSymbol());
                if (!validMove) {
                    System.out.println("Die Position ist bereits belegt!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Bitte eine gültige Zahl eingeben");
                scanner.nextLine();
            }
            }
        }
    }

    /**
     * Switches the current player between the human player and the computer player.
     * This method updates the currentPlayer field by toggling between the two
     * player objects, ensuring that the turns alternate during the game.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == humanPlayer) ? computerPlayer : humanPlayer;
    }

    /**
     * Determines whether the game is over based on the state of the game board.
     * The game ends if the board is completely filled or if a player has won.
     *
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        return board.isFull() || board.hasWinner();
    }
}
