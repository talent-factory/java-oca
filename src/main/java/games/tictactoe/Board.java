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

/**
 * Represents a tic-tac-toe game board. This class provides methods for initializing the board,
 * placing symbols, checking for a winner, and determining whether the board is full.
 * <p>
 * The board is represented as a 3x3 grid where each cell can hold a symbol ('X' or 'O')
 * or remain empty to indicate that the position has not yet been occupied.
 */
public class Board {

    private static final int SIZE = 3;
    private static final char EMPTY = ' ';
    private final char[][] grid;

    /**
     * Constructs a new Board instance, initializing the game board with the default settings.
     * <p>
     * This constructor creates a two-dimensional array representing the board's grid and
     * calls the `initializeBoard` method to set all cells to the default empty state, ensuring
     * that the board starts in a clean state for gameplay.
     * <p>
     * The Board class acts as the central structure for managing the state of the game,
     * including tracking player moves and validating the game rules.
     */
    public Board() {
        grid = new char[SIZE][SIZE];
        initializeBoard();
    }

    /**
     * Initializes the game board by setting all cells in the grid to the EMPTY state.
     * <p>
     * This method iterates through every position on the board's grid,
     * represented as a two-dimensional array, and assigns the EMPTY value
     * to each cell. It ensures that the board starts in a clean state with
     * no symbols placed.
     * <p>
     * This method is typically called during the board's initialization
     * or when resetting the game for a new round.
     */
    private void initializeBoard() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = EMPTY;
            }
        }
    }

    /**
     * Prints the current state of the game board to the console. The board is displayed
     * as a grid with rows and columns, with each cell containing a symbol corresponding
     * to the game's state at that position. Each row is separated by a newline for clarity.
     * <p>
     * The method iterates over the board's grid, displaying the contents of the grid's
     * cells in sequential order. Horizontal lines are represented with "|" to separate
     * the cells within a row.
     * <p>
     * This method is typically called after a move is made to display the updated
     * game board to the players.
     */
    public void printBoard() {
        for (int row = 0; row < SIZE; row++) {
            System.out.print("|");
            for (int col = 0; col < SIZE; col++) {
                System.out.printf(" %c |", grid[row][col]);
            }
            System.out.println(); // Zeilenumbruch innerhalb der Tabelle
        }
    }

    /**
     * Checks if the game board is completely filled, meaning that there
     * are no empty cells remaining on the grid.
     *
     * @return true if the board is completely filled, false otherwise
     */
    public boolean isFull() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (grid[row][col] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks whether there is a winner on the board by evaluating rows, columns, and diagonals.
     *
     * @return true if there is a winner (defined as three matching non-empty symbols in a row, column, or diagonal),
     * false otherwise.
     */
    public boolean hasWinner() {

        // Zeilen überprüfen
        for (int row = 0; row < SIZE; row++) {
            if (grid[row][0] != EMPTY &&
                    grid[row][0] == grid[row][1] &&
                    grid[row][1] == grid[row][2]) {
                return true;
            }
        }

        // Spalten überprüfen
        for (int col = 0; col < SIZE; col++) {
            if (grid[0][col] != EMPTY &&
                    grid[0][col] == grid[1][col] &&
                    grid[1][col] == grid[2][col]) {
                return true;
            }
        }

        // Diagonalen überprüfen
        if (grid[0][0] != EMPTY &&
                grid[0][0] == grid[1][1] &&
                grid[1][1] == grid[2][2]) {
            return true;
        }

        return grid[0][2] != EMPTY &&
                grid[0][2] == grid[1][1] &&
                grid[1][1] == grid[2][0];
    }

    /**
     * Places the specified symbol at the given position on the board if the position is valid and
     * currently empty.
     *
     * @param position the position on the board where the symbol should be placed (1-9, where 1 is the top-left and 9 is the bottom-right)
     * @param symbol   the character representing the player's symbol to place on the board
     * @return true if the symbol was successfully placed, false if the position is invalid or already occupied
     */
    public boolean placeSymbol(int position, char symbol) {
        int row = (position - 1) / SIZE;
        int col = (position - 1) % SIZE;

        if (grid[row][col] == EMPTY) {
            grid[row][col] = symbol;
            return true;
        }

        return false;
    }
}
