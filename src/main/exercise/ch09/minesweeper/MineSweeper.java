package ch09.minesweeper;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

@SuppressWarnings("all")
public class MineSweeper extends JFrame {

    // Will be used for redrawing the GUI component.
    private static MineSweeper mineSweeper;
    // Number of squares to be drawn on the board
    private final int GRID_SIZE;
    // Space in pixels bettween squares drawn on the board
    private final int SPACING = 1;
    // Size in pixels of an indiwidual square used on our board
    private final int SQUARE_SIZE = 40;
    // Startposition (upper left corner) of the board
    private final int X_OFFSET = 0, Y_OFFSET = 22;
    // Current position of the mouse pointer
    private double mousePositionX, mousePositionY;


    public MineSweeper(final int squares) {

        GRID_SIZE = squares;

        initUI();

        mineSweeper = this;
    }

    public static void main(String[] args) {
        // Default value, if no valid argiment is given
        int size = 8;
        try {
            size = Integer.parseInt(args[0]);
        } catch (Exception ignored) {
        }

        new MineSweeper(size);
    }

    /**
     * Initialisierung des GUIs mit all seinen sichtbaren
     * Komponenten.
     */
    private void initUI() {
        int width = X_OFFSET +
                (GRID_SIZE * SQUARE_SIZE) + SPACING;
        int height = Y_OFFSET +
                (GRID_SIZE * SQUARE_SIZE) + SPACING;

        this.setTitle("Minesweeper");
        this.setSize(width, height);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        Board board = new Board(width, height);
        this.setContentPane(board);

        this.addMouseMotionListener(new Move());
        this.setVisible(true);
    }

    /**
     * Definition unseres Boards mit allen Feldern. Die Zellen werden
     * entsprechend eingefärbt (und dargestellt).
     */
    private class Board extends JPanel {
        private final int width, height;

        Board(final int width, final int height) {
            this.width = width;
            this.height = height;
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            graphics.setColor(Color.DARK_GRAY);
            graphics.fillRect(0, 0, width, height);


            for (int row = 0; row < GRID_SIZE; row++) {
                for (int col = 0; col < GRID_SIZE; col++) {

                    int y = (row * SQUARE_SIZE) + SPACING;
                    int x = (col * SQUARE_SIZE) + SPACING;

                    // Initial color of all squares
                    graphics.setColor(Color.LIGHT_GRAY);

                    graphics.fillRect(x, y,
                            SQUARE_SIZE - SPACING, SQUARE_SIZE - SPACING);

                }
            }
        }
    }

    /**
     * Callback-Methoden für jede Mausbewegung auf unserem Board.
     */
    private class Move extends MouseAdapter {

        public void mouseMoved(MouseEvent e) {
            mousePositionX = e.getPoint().getX();
            mousePositionY = e.getPoint().getY();

            System.out.println("Position: [" + mousePositionX + "," + mousePositionY + "]");
            mineSweeper.repaint();
        }
    }

}
