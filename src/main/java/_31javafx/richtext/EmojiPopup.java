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

import com.gluonhq.emoji.Emoji;
import com.gluonhq.emoji.EmojiCategory;
import com.gluonhq.emoji.EmojiData;
import com.gluonhq.emoji.EmojiSkinTone;
import com.gluonhq.emoji.util.EmojiImageUtils;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.PseudoClass;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.event.WeakEventHandler;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.stage.Popup;
import javafx.stage.Window;
import javafx.stage.WindowEvent;
import javafx.util.Duration;
import lombok.Getter;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.stream.Stream;

import static com.gluonhq.emoji.EmojiData.emojiFromCategory;
import static com.gluonhq.emoji.EmojiData.search;

public class EmojiPopup extends PopupControl {

    private static final String DEFAULT_STYLE_CLASS = "emoji-popup";

    @Getter
    private final StackPane root;
    private final EventHandler<WindowEvent> closePopupOnOwnerWindowCloseLambda;
    private final WeakEventHandler<WindowEvent> closePopupOnOwnerWindowClose;
    private final ResourceBundle resourceBundle;
    // contentNodeProperty
    private final ObjectProperty<Node> contentNodeProperty = new SimpleObjectProperty<>(this, "contentNode") {
        @Override
        protected void invalidated() {
            if (get() == null) {
                throw new IllegalArgumentException("content node can not be null");
            }
            root.getChildren().setAll(get());
        }
    };
    /**
     * Defines the action to be performed when an emoji is selected
     */
    private final ObjectProperty<EventHandler<ActionEvent>> onAction = new SimpleObjectProperty<>(this, "onAction");
    // skinToneProperty
    private final ObjectProperty<EmojiSkinTone> skinToneProperty = new SimpleObjectProperty<>(this, "skinTone", EmojiSkinTone.NO_SKIN_TONE);
    private Window ownerWindow;

    public EmojiPopup() {
        super();

        root = new StackPane();
        resourceBundle = ResourceBundle.getBundle("com.gluonhq.richtextarea.samples.popup.emoji-popup", Locale.getDefault());

        getStyleClass().add(DEFAULT_STYLE_CLASS);
        root.getStylesheets().add(EmojiPopup.class.getResource("emoji-popup.css").toExternalForm());

        setContentNode(createContent());

        closePopupOnOwnerWindowCloseLambda = e -> ownerWindowHiding();
        closePopupOnOwnerWindowClose = new WeakEventHandler<>(closePopupOnOwnerWindowCloseLambda);

        setAutoHide(true);
    }

    @Override
    protected Skin<?> createDefaultSkin() {
        return new EmojiPopupSkin(this);
    }

    @Override
    public final void show(Window ownerWindow, double anchorX, double anchorY) {
        super.show(ownerWindow, anchorX, anchorY);
        this.ownerWindow = ownerWindow;
        ownerWindow.addEventFilter(WindowEvent.WINDOW_HIDING, closePopupOnOwnerWindowClose);
    }

    public void show(Node owner) {
        Bounds bounds = Objects.requireNonNull(owner).localToScreen(owner.getBoundsInLocal());
        show(owner, bounds.getMaxX(), bounds.getMinY());
    }

    @Override
    public void show(Node owner, double x, double y) {
        if (ownerWindow != null && this.isShowing()) {
            super.hide();
        }
        if (owner == null) {
            throw new IllegalArgumentException("owner can not be null");
        }
        ownerWindow = owner.getScene().getWindow();
        super.show(owner, x, y);
        ownerWindow.addEventFilter(WindowEvent.WINDOW_HIDING, closePopupOnOwnerWindowClose);
    }

    private void ownerWindowHiding() {
        this.hide();
        if (this.ownerWindow != null) {
            this.ownerWindow.removeEventFilter(WindowEvent.WINDOW_HIDING, this.closePopupOnOwnerWindowClose);
        }

    }

    public final ObjectProperty<Node> contentNodeProperty() {
        return contentNodeProperty;
    }

    public final Node getContentNode() {
        return contentNodeProperty.get();
    }

    public final void setContentNode(Node value) {
        contentNodeProperty.set(value);
    }

    public final ObjectProperty<EventHandler<ActionEvent>> onActionProperty() {
        return onAction;
    }

    public final EventHandler<ActionEvent> getOnAction() {
        return onAction.get();
    }

    public final void setOnAction(EventHandler<ActionEvent> value) {
        onAction.set(value);
    }

    public final ObjectProperty<EmojiSkinTone> skinToneProperty() {
        return skinToneProperty;
    }

    public final EmojiSkinTone getSkinTone() {
        return skinToneProperty.get();
    }

    public final void setSkinTone(EmojiSkinTone value) {
        skinToneProperty.set(value);
    }

    private Node createContent() {
        final TopPanel topPanel = new TopPanel();
        final EmojiPanel emojiPanel = new EmojiPanel(topPanel.getSelected());
        emojiPanel.categoryProperty().bind(topPanel.selectedProperty());

        final BorderPane borderPane = new BorderPane();
        borderPane.getStyleClass().add("content-node");
        borderPane.setTop(topPanel);
        borderPane.setCenter(emojiPanel);
        return borderPane;
    }

    /******************************************
     *
     * Private Classes
     *
     ******************************************/
    private static class TopPanel extends HBox {

        // selected
        private final ObjectProperty<EmojiCategory> selected = new SimpleObjectProperty<>(this, "selected");

        TopPanel() {
            final ToggleGroup toggleGroup = new ToggleGroup();
            toggleGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    setSelected((EmojiCategory) newValue.getUserData());
                }
            });

            for (EmojiCategory category : EmojiCategory.values()) {
                final ToggleButton button = new ToggleButton() {
                    @Override
                    public void fire() {
                        if (!isSelected()) {
                            super.fire();
                        }
                    }
                };
                button.setToggleGroup(toggleGroup);
                button.getStyleClass().add("emoji-toggle");
                button.setUserData(category);
                final Tooltip tooltip = new Tooltip(category.categoryName());
                tooltip.setShowDuration(Duration.millis(2000));
                button.setTooltip(tooltip);
                final Region graphic = new Region();
                graphic.getStyleClass().addAll(category.getStyleClass(), "graphic");
                button.setGraphic(graphic);
                HBox.setHgrow(button, Priority.ALWAYS);
                getChildren().add(button);
            }
            toggleGroup.selectToggle(toggleGroup.getToggles().get(0));
            getStyleClass().add("top-box");
        }

        final ObjectProperty<EmojiCategory> selectedProperty() {
            return selected;
        }

        final EmojiCategory getSelected() {
            return selected.get();
        }

        final void setSelected(EmojiCategory value) {
            selected.set(value);
        }
    }

    private class EmojiPanel extends BorderPane {

        private final ObjectProperty<Emoji> focusedEmoji;
        private final GridPane content;
        private final ToggleGroup skinToneToogleGroup = new ToggleGroup();

        // category
        private final ObjectProperty<EmojiCategory> category = new SimpleObjectProperty<>(this, "category");

        EmojiPanel(EmojiCategory category) {

            this.focusedEmoji = new SimpleObjectProperty<>();
            content = new GridPane();
            content.getStyleClass().add("emoji-container");
            setCategory(category);

            final ScrollPane scrollPane = new ScrollPane(content);
            scrollPane.setFitToWidth(true);
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

            setTop(createHeader());
            setCenter(scrollPane);
            setBottom(createFootPanel());
            getStyleClass().add("emoji-panel");

            loadEmojis(category);
            categoryProperty().addListener((observable, oldValue, newValue) -> loadEmojis(newValue));
            skinToneProperty().addListener((observable, oldValue, newValue) -> loadEmojis(getCategory()));
        }

        final ObjectProperty<EmojiCategory> categoryProperty() {
            return category;
        }

        final EmojiCategory getCategory() {
            return category.get();
        }

        final void setCategory(EmojiCategory value) {
            category.set(value);
        }

        private VBox createHeader() {

            final TextField searchField = new TextField();

            final Label headerLabel = new Label();
            headerLabel.textProperty().bind(Bindings.createStringBinding(() ->
                    resourceBundle.getString("TAB.NAME." + getCategory()), categoryProperty()));
            headerLabel.getStyleClass().add("header-label");

            searchField.textProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue.isEmpty()) {
                    focusedEmoji.set(null);
                    loadEmojis(getCategory());
                    headerLabel.textProperty().bind(Bindings.createStringBinding(() -> getCategory().categoryName(), categoryProperty()));
                } else {
                    loadEmojisFromText(newValue);
                    headerLabel.textProperty().unbind();
                    headerLabel.setText(resourceBundle.getString("LABEL.NAME.SEARCH"));
                }
            });

            final VBox header = new VBox(searchField, headerLabel);
            header.getStyleClass().add("header");
            return header;
        }

        private void loadEmojisFromText(String text) {
            content.getChildren().clear();

            int columnIndex = 0;
            int rowIndex = 0;
            final List<Emoji> emojiList = search(text);
            if (emojiList.size() > 0) {
                for (Emoji emoji : emojiList) {
                    final StackPane emojiContainer = createEmoji(emoji);
                    content.add(emojiContainer, columnIndex++, rowIndex);

                    // Keep GridPane to a maximum of 9 rows
                    if (columnIndex > 8) {
                        columnIndex = 0;
                        rowIndex++;
                    }
                }
                focusedEmoji.set(null);
            } else {
                focusedEmoji.set(noEmojiFound());
            }
        }

        private void loadEmojis(EmojiCategory category) {
            content.getChildren().clear();

            int columnIndex = 0;
            int rowIndex = 0;
            for (Emoji emoji : emojiFromCategory(category.categoryName())) {
                if (!EmojiData.emojiWithoutTone(emoji).equals(emoji)) {
                    // only select toneless emojis, so skin tone can be applied later on
                    continue;
                }
                final StackPane emojiContainer = createEmoji(emoji);
                content.add(emojiContainer, columnIndex++, rowIndex);

                // Keep GridPane to a maximum of 9 rows
                if (columnIndex > 8) {
                    columnIndex = 0;
                    rowIndex++;
                }
            }
        }

        private StackPane createEmoji(Emoji emoji) {
            final Emoji emojiWithTone = EmojiData.emojiWithTone(emoji, getSkinTone());
            final ImageView imageView = EmojiImageUtils.emojiView(emojiWithTone, 20);
            final StackPane emojiContainer = new StackPane(imageView);
            emojiContainer.getStyleClass().add("emoji");
            emojiContainer.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> focusedEmoji.set(emoji));
            emojiContainer.addEventHandler(MouseEvent.MOUSE_EXITED, e -> focusedEmoji.set(null));
            emojiContainer.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> {
                if (getOnAction() != null) {
                    getOnAction().handle(new ActionEvent(emojiWithTone, this));
                }
            });
            return emojiContainer;
        }

        private HBox createFootPanel() {
            final HBox box = new HBox();
            box.getStyleClass().add("foot-box");
            box.getChildren().add(createHoverPanel());
            final Pane pane = new Pane();
            pane.setPrefWidth(10);
            pane.setPrefHeight(10);
            HBox.setHgrow(pane, Priority.SOMETIMES);
            box.getChildren().add(pane);

            Button skinButton = new Button();
            skinButton.getStyleClass().setAll("skin-button");
            skinButton.graphicProperty().bind(Bindings.createObjectBinding(() -> getSkinTone().getImageView(), skinToneProperty()));
            skinButton.setOnAction(a -> showSkinsPopup(skinButton));

            box.getChildren().add(skinButton);
            return box;
        }

        private Node createHoverPanel() {
            final Label emojiName = new Label();
            emojiName.getStyleClass().add("name");
            final Label emojiShortName = new Label();
            emojiShortName.getStyleClass().add("code-name");
            final VBox vBox = new VBox(emojiName, emojiShortName);
            vBox.getStyleClass().add("labels");

            final StackPane emojiPane = new StackPane();
            emojiPane.getStyleClass().add("image-pane");
            final HBox hoverPanel = new HBox(emojiPane, vBox);
            hoverPanel.getStyleClass().add("hover-panel");

            focusedEmoji.addListener((o, ov, nv) -> {
                if (nv == null) {
                    emojiPane.getChildren().clear();
                    emojiName.setText("");
                    emojiShortName.setText("");
                } else {
                    final Emoji emojiWithTone = (nv.getSkinVariationMap() != null && getSkinTone() != EmojiSkinTone.NO_SKIN_TONE) ?
                            nv.getSkinVariationMap().getOrDefault(getSkinTone().getUnicode(), nv) :
                            nv;
                    emojiPane.getChildren().add(EmojiImageUtils.emojiView(emojiWithTone, 32));
                    emojiName.setText(nv.getShortName());
                    emojiShortName.setText(nv.getCodeName());
                }
            });
            return hoverPanel;
        }

        private void showSkinsPopup(Button skinButton) {
            final Popup popup = new Popup();
            popup.setAutoFix(true);
            popup.setAutoHide(true);
            popup.setHideOnEscape(true);

            HBox content = new HBox();
            content.getStylesheets().addAll(skinButton.getScene().getStylesheets());
            content.getStylesheets().add(EmojiPopup.class.getResource("emoji-popup.css").toExternalForm());
            content.getStyleClass().add("popup-box");
            content.setPrefHeight(skinButton.getHeight());
            Stream.of(EmojiSkinTone.values())
                    .forEach(tone -> {
                        Button item = new Button(null, tone.getImageView());
                        item.getStyleClass().setAll("item");
                        if (getSkinTone().getUnicode().equals(tone.getUnicode())) {
                            item.pseudoClassStateChanged(PseudoClass.getPseudoClass("selected"), true);
                        }
                        item.setOnAction(e -> {
                            setSkinTone(tone);
                            popup.hide();
                        });
                        content.getChildren().add(item);
                    });
            popup.getContent().add(content);
            Bounds point2D = skinButton.localToScreen(skinButton.getLayoutBounds());
            content.layout();
            content.applyCss();
            popup.show(skinButton, point2D.getMaxX() - content.prefWidth(-1), point2D.getMinY());
        }

        private Emoji noEmojiFound() {
            final Emoji noEmojiFound = new Emoji() {
                @Override
                public String getCodeName() {
                    return resourceBundle.getString("LABEL.NAME.NO.EMOJI");
                }
            };
            EmojiData.emojiFromShortName("cry").ifPresent(cry -> {
                noEmojiFound.setSheetY(cry.getSheetY());
                noEmojiFound.setSheetX(cry.getSheetX());
            });
            noEmojiFound.setShortName(resourceBundle.getString("LABEL.HEAD.NO.EMOJI"));
            return noEmojiFound;
        }
    }

}
