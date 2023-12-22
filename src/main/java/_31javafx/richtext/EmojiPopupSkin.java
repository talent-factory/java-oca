/*
 * Released under MIT License
 *
 * Copyright (©) 2023. Daniel Senften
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

package _31javafx.richtext;

import javafx.beans.binding.Bindings;
import javafx.scene.Node;
import javafx.scene.control.Skin;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

public class EmojiPopupSkin implements Skin<EmojiPopup> {
    private final BorderPane content;
    private final StackPane stackPane;
    private final EmojiPopup emojiPopup;

    public EmojiPopupSkin(EmojiPopup emojiPopup) {
        this.emojiPopup = emojiPopup;
        stackPane = emojiPopup.getRoot();
        stackPane.setPickOnBounds(false);
        Bindings.bindContent(stackPane.getStyleClass(), emojiPopup.getStyleClass());
        content = new BorderPane();
        emojiPopup.contentNodeProperty().addListener((obs, ov, nv) -> content.setCenter(nv));
        content.setCenter(emojiPopup.getContentNode());
        content.getStyleClass().add("content");
        stackPane.getChildren().add(content);
    }

    @Override
    public EmojiPopup getSkinnable() {
        return emojiPopup;
    }

    @Override
    public Node getNode() {
        return stackPane;
    }

    @Override
    public void dispose() {

    }
}
