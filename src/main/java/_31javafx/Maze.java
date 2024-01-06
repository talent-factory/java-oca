/*
 * Released under MIT License
 *
 * Copyright (©) 2024. Daniel Senften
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

package _31javafx;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * Creates a random maze, then solves it by finding a path from the
 * upper left corner to the lower right corner.  After doing
 * one maze, it waits a while then starts over by creating a
 * new random maze.  The point of the program is to visualize
 * the process.
 *
 * @see <a href="https://math.hws.edu/javanotes/source/chapter9/Maze.java">Hobart and William Smith Colleges</a>
 */
public class Maze extends Application implements Runnable {

    final static int backgroundCode = 0;
    final static int wallCode = 1;
    final static int pathCode = 2;
    final static int emptyCode = 3;
    final static int visitedCode = 4;
    /**
     * Description of the state of maze.  The value of {@code maze[i][j]}
     * is one of the constants wallCode, pathcode, emptyCode,
     * or visitedCode.  (Value can also be negative, temporarily,
     * inside createMaze().)
     * <p>
     * A maze is made up of walls and corridors. {@code maze[i][j]}
     * is either part of a wall or part of a corridor. A cell
     * that is part of a corridor is represented by pathCode
     * if it is part of the current path through the maze, by
     * visitedCode if it has already been explored without finding
     * a solution, and by emptyCode if it has not yet been explored.
     */
    int[][] maze;

    Canvas canvas;          // the canvas where the maze is drawn and which fills the whole window
    GraphicsContext g;      // graphics context for drawing on the canvas
    Color[] color;          // colors associated with the preceding 5 constants;

    int rows = 31;          // number of rows of cells in maze, including a wall around edges
    int columns = 41;       // number of columns of cells in maze, including a wall around edges
    int blockSize = 12;     // size of each cell
    int sleepTime = 4000;   // wait time after solving one maze before making another, in milliseconds
    int speedSleep = 40;    // short delay between steps in making and solving maze

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Sets up the application by creating a maze and displaying it on the stage.
     *
     * @param stage the primary stage for this application, onto which the application scene can be set.
     *              Applications may create other stages, if needed, but they will not be primary stages.
     */
    public void start(Stage stage) {

        color = new Color[]{
                Color.rgb(200, 0, 0),
                Color.rgb(200, 0, 0),
                Color.rgb(128, 128, 255),
                Color.WHITE,
                Color.rgb(200, 200, 200)
        };

        maze = new int[rows][columns];
        canvas = new Canvas(columns * blockSize, rows * blockSize);
        g = canvas.getGraphicsContext2D();
        g.setFill(color[backgroundCode]);
        g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("Maze Generator/Solve");
        stage.show();

        Thread runner = new Thread(this);
        runner.setDaemon(true);  // so thread will not stop program from ending
        runner.start();
    }

    /**
     * Fill the specified square of the grid with the
     * color specified by colorCode, which has to be
     * one of the constants emptyCode, wallCode, etc.
     */
    void drawSquare(int row, int column, int colorCode) {
        Platform.runLater(() -> {
            g.setFill(color[colorCode]);
            int x = blockSize * column;
            int y = blockSize * row;
            g.fillRect(x, y, blockSize, blockSize);
        });
    }

    /**
     * Run method for thread repeatedly makes a maze and then solves it.
     * Note that all access to the canvas by the thread is done using
     * Platform.runLater(), so that all drawings to the canvas actually
     * take place on the application thread.
     */
    @SuppressWarnings({"BusyWait", "InfiniteLoopStatement"})
    public void run() {

        while (true) {
            try {
                Thread.sleep(1000);
            } // wait a bit before starting
            catch (InterruptedException ignored) {
            }

            makeMaze();
            solveMaze(1, 1);

            synchronized (this) {
                try {
                    wait(sleepTime);
                } catch (InterruptedException ignored) {
                }
            }

            Platform.runLater(() -> {
                g.setFill(color[backgroundCode]);
                g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
            });
        }
    }

    /**
     * Create a random maze.  The strategy is to start with
     * a grid of disconnected "rooms" separated by walls,
     * then look at each of the separating walls, in a random
     * order.  If tearing down a wall would not create a loop
     * in the maze, then tear it down.  Otherwise, leave it in place.
     */
    void makeMaze() {

        int i, j;
        int emptyCt = 0; // number of rooms
        int wallCt = 0;  // number of walls

        int[] wallrow = new int[(rows * columns) / 2];  // position of walls between rooms
        int[] wallcol = new int[(rows * columns) / 2];

        for (i = 0; i < rows; i++)  // start with everything being a wall
            for (j = 0; j < columns; j++)
                maze[i][j] = wallCode;

        for (i = 1; i < rows - 1; i += 2) { // make a grid of empty rooms
            for (j = 1; j < columns - 1; j += 2) {
                emptyCt++;
                maze[i][j] = -emptyCt;  // each room is represented by a different negative number
                if (i < rows - 2) {  // record information about the wall below this room
                    wallrow[wallCt] = i + 1;
                    wallcol[wallCt] = j;
                    wallCt++;
                }
                if (j < columns - 2) {  // record information about wall to right of this room
                    wallrow[wallCt] = i;
                    wallcol[wallCt] = j + 1;
                    wallCt++;
                }
            }
        }

        Platform.runLater(() -> {
            g.setFill(color[emptyCode]);
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < columns; c++) {
                    if (maze[r][c] < 0)
                        g.fillRect(c * blockSize, r * blockSize, blockSize, blockSize);
                }
            }
        });

        synchronized (this) {
            try {
                wait(1000);
            } catch (InterruptedException ignored) {
            }
        }

        int r;
        for (i = wallCt - 1; i > 0; i--) {
            r = (int) (Math.random() * i);  // choose a wall randomly and maybe tear it down
            tearDown(wallrow[r], wallcol[r]);
            wallrow[r] = wallrow[i];
            wallcol[r] = wallcol[i];
        }

        for (i = 1; i < rows - 1; i++)  // replace negative values in maze[][] with emptyCode
            for (j = 1; j < columns - 1; j++)
                if (maze[i][j] < 0)
                    maze[i][j] = emptyCode;

        synchronized (this) {
            try {
                wait(1000);
            } catch (InterruptedException ignore) {
            }
        }
    }

    /**
     * Tear down a wall, unless doing so will form a loop.  Tearing down a wall
     * joins two "rooms" into one "room".  (Rooms begin to look like corridors
     * as they grow.) When a wall is torn down, the room codes on one side are
     * converted to match those on the other side, so all the cells in a room
     * have the same code.  Note that if the room codes on both sides of a
     * wall already have the same code, then tearing down that wall would
     * create a loop, so the wall is left in place.
     */
    void tearDown(int row, int col) {
        if (row % 2 == 1 && maze[row][col - 1] != maze[row][col + 1]) {
            // row is odd; wall separates rooms horizontally
            fill(row, col - 1, maze[row][col - 1], maze[row][col + 1]);
            maze[row][col] = maze[row][col + 1];
            drawSquare(row, col, emptyCode);
            synchronized (this) {
                try {
                    wait(speedSleep);
                } catch (InterruptedException ignore) {
                }
            }
        } else if (row % 2 == 0 && maze[row - 1][col] != maze[row + 1][col]) {
            // row is even; wall separates rooms vertically
            fill(row - 1, col, maze[row - 1][col], maze[row + 1][col]);
            maze[row][col] = maze[row + 1][col];
            drawSquare(row, col, emptyCode);
            synchronized (this) {
                try {
                    wait(speedSleep);
                } catch (InterruptedException ignore) {
                }
            }
        }
    }

    /**
     * Called by tearDown() to change "room codes".
     * (My algorithm really should have used the standard
     * union/find data structure.)
     */
    void fill(int row, int col, int replace, int replaceWith) {
        if (maze[row][col] == replace) {
            maze[row][col] = replaceWith;
            fill(row + 1, col, replace, replaceWith);
            fill(row - 1, col, replace, replaceWith);
            fill(row, col + 1, replace, replaceWith);
            fill(row, col - 1, replace, replaceWith);
        }
    }

    /**
     * Try to solve the maze by continuing a current path from position
     * (row,col).  Return true if a solution is found.  The maze is
     * considered to be solved if the path reaches the lower right cell.
     */
    boolean solveMaze(int row, int col) {
        if (maze[row][col] == emptyCode) {
            maze[row][col] = pathCode;      // add this cell to the path
            drawSquare(row, col, pathCode);
            if (row == rows - 2 && col == columns - 2)
                return true;  // path has reached goal
            try {
                Thread.sleep(speedSleep);
            } catch (InterruptedException ignore) {
            }
            if (solveMaze(row - 1, col) ||     // try to solve maze by extending a path
                    solveMaze(row, col - 1) ||     //    in each possible direction
                    solveMaze(row + 1, col) ||
                    solveMaze(row, col + 1))
                return true;
            // maze cannot be solved from this cell, so backtrack out of the cell
            maze[row][col] = visitedCode;   // mark cell as having been visited
            drawSquare(row, col, visitedCode);
            synchronized (this) {
                try {
                    wait(speedSleep);
                } catch (InterruptedException ignore) {
                }
            }
        }
        return false;
    }

}
