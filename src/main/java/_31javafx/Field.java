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

import javafx.scene.control.Button;

/**
 * Represents a single field in a game board.
 * Each field has a graphical representation on the UI,
 * as well as information about whether it is a {@code mine},
 * the number of neighboring mines, and whether it has been revealed.
 * <p>
 * The field is represented by a Button object on the UI.
 * The minefield can be set using the {@code mine}' variable, with a value of 1 indicating that the field is a {@code mine}.
 * The number of neighboring mines can be set using the {@code neighbours} variable.
 * The 'revealed' variable indicates whether the field has been visited.
 * <p>
 * The coordinates of the field on the game board are represented by the 'row' and 'col' variables.
 */
class Field {
    final int row, col;
    Button node;      // Darzstellender Knoten auf dem UI
    boolean mine;     // True, falls dies Feld mit einer Mine belegt ist
    int neighbours;   // Anzahl Minen in der Nachbarschaft
    boolean revealed; // Der Knoten wurde bereits besucht

    public Field(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
