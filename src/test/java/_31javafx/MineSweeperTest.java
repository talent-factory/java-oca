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

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import static org.junit.jupiter.api.Assertions.*;

class MineSweeperTest extends ApplicationTest {

    private MineSweeper game;

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
//        game = new MineSweeper();
//        game.initFields(grid);
        stage.setScene(new Scene(grid, 800, 600));
        stage.show();
    }

    @Test
    public void testInitFields() {
        int numButtons = (int) lookup(".button").queryAll().size();
        assertEquals(game.SIZE * game.SIZE, numButtons);

        // Füge hier weitere Asserts und Tests hinzu
    }

    @Test
    void getFieldWithinBounds() {
        Field[][] fieldArray = {
                { new Field(0,0), new Field(0, 1)},
                {new Field(1,0), new Field(1,1)}
        };

        int row = 1;
        int col = 1;

        Field result = game.getField(row, col);
        // Assertions depend on how your Field class is implemented and what you put in your array
        // Replace the following line with more meaningful assertions
        assertNotNull(result);
    }

    @Test
    void getFieldOutOfBounds() {
        int row = 100;
        int col = 100;
        Field result = game.getField(row, col);

        assertNull(result);
    }
}
