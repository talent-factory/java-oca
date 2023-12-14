package _31javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class SimpleTextEditor extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        TextArea textArea = createTextArea();
        ComboBox<String> fontComboBox = createFontComboBox(textArea);
        ComboBox<Double> fontSizeComboBox = createFontSizeComboBox(textArea);
        Button boldButton = createBoldButton(textArea);
        Button italicButton = createItalicButton(textArea);
        ToolBar toolBar = new ToolBar(fontComboBox, fontSizeComboBox, boldButton, italicButton);

        VBox vBox = new VBox(toolBar, textArea);
        Scene scene = new Scene(vBox);
        setupPrimaryStage(primaryStage, scene);
    }

    private TextArea createTextArea() {
        return new TextArea();
    }

    /**
     * Creates a font selection combo box for the given text area.
     *
     * @param textArea the text area to apply the font selection to
     * @return the font selection combo box
     */
    private ComboBox<String> createFontComboBox(TextArea textArea) {
        ComboBox<String> fontComboBox = new ComboBox<>();
        fontComboBox.getItems().addAll("Frutiger", "Courier New", "Times New Roman");
        fontComboBox.getSelectionModel().select("Frutiger");
        fontComboBox.setOnAction(e -> updateFont(textArea, fontComboBox));
        return fontComboBox;
    }

    /**
     * Creates a font size selection combo box for the given text area.
     *
     * @param textArea the text area to apply the font size selection to
     * @return the font size selection combo box
     */
    private ComboBox<Double> createFontSizeComboBox(TextArea textArea) {
        ComboBox<Double> fontSizeComboBox = new ComboBox<>();
        fontSizeComboBox.getItems().addAll(8.0, 10.0, 12.0, 14.0, 16.0, 18.0, 20.0);
        fontSizeComboBox.getSelectionModel().select(12.0);
        fontSizeComboBox.setOnAction(e -> updateFont(textArea, fontSizeComboBox));
        return fontSizeComboBox;
    }

    /**
     * Creates a bold button that sets the font style of the given text area to bold.
     *
     * @param textArea the text area to apply the bold font style
     * @return the bold button
     */
    private Button createBoldButton(TextArea textArea) {
        Button boldButton = new Button("Fett");
        boldButton.setOnAction(e -> textArea.setFont(Font.font(textArea.getFont().getFamily(), FontWeight.BOLD, textArea.getFont().getSize())));
        return boldButton;
    }

    /**
     * Creates an italic button that sets the font style of the given text area to italic.
     *
     * @param textArea the text area to apply the italic font style
     * @return the italic button
     */
    private Button createItalicButton(TextArea textArea) {
        Button italicButton = new Button("Kursiv");
        italicButton.setOnAction(e -> textArea.setFont(Font.font(textArea.getFont().getFamily(), FontPosture.ITALIC, textArea.getFont().getSize())));
        return italicButton;
    }

    /**
     * Sets up the primary stage with the given stage and scene objects.
     *
     * @param primaryStage the primary stage to set up
     * @param scene the scene to set on the primary stage
     */
    private void setupPrimaryStage(Stage primaryStage, Scene scene) {
        primaryStage.setTitle("Einfacher Texteditor");
        primaryStage.setScene(scene);
        primaryStage.sizeToScene();
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /**
     * Updates the font of the given TextArea based on the selected font in the ComboBox.
     *
     * @param textArea the TextArea to update the font for
     * @param fontComboBox the ComboBox containing the list of available fonts
     */
    private void updateFont(TextArea textArea, ComboBox<?> fontComboBox) {
        String fontName = fontComboBox.getValue().toString();
        double fontSize = Double.parseDouble(fontComboBox.getValue().toString());
        textArea.setFont(Font.font(fontName, fontSize));
    }

    /**
     * Updates the font of the given TextArea based on the selected font and font size in the ComboBoxes.
     *
     * @param textArea the TextArea to update the font for
     * @param fontComboBox the ComboBox containing the list of available fonts
     * @param fontSizeComboBox the ComboBox containing the list of available font sizes
     */
    private void updateFont(TextArea textArea, ComboBox<String> fontComboBox, ComboBox<Double> fontSizeComboBox) {
        String fontName = fontComboBox.getValue();
        double fontSize = fontSizeComboBox.getValue();
        textArea.setFont(Font.font(fontName, fontSize));
    }
}
