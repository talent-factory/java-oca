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

        // Textfläche für die Eingabe
        TextArea textArea = new TextArea();

        // Schriftarten-ComboBox
        ComboBox<String> fontComboBox = new ComboBox<>();
        fontComboBox.getItems().addAll("Frutiger", "Courier New", "Times New Roman");
        fontComboBox.getSelectionModel().select("Frutiger"); // Standardauswahl

        // Schriftgrößen-ComboBox
        ComboBox<Double> fontSizeComboBox = new ComboBox<>();
        fontSizeComboBox.getItems().addAll(8.0, 10.0, 12.0, 14.0, 16.0, 18.0, 20.0);
        fontSizeComboBox.getSelectionModel().select(12.0); // Standardauswahl

        // Fett und Kursiv Buttons
        Button boldButton = new Button("Fett");
        Button italicButton = new Button("Kursiv");

        // Event-Handler für Schriftart und Schriftgröße
        fontComboBox.setOnAction(e -> updateFont(textArea, fontComboBox, fontSizeComboBox));
        fontSizeComboBox.setOnAction(e -> updateFont(textArea, fontComboBox, fontSizeComboBox));

        // Event-Handler für Fett und Kursiv
        boldButton.setOnAction(e -> textArea.setFont(Font.font(textArea.getFont().getFamily(), FontWeight.BOLD, textArea.getFont().getSize())));
        italicButton.setOnAction(e -> textArea.setFont(Font.font(textArea.getFont().getFamily(), FontPosture.ITALIC, textArea.getFont().getSize())));

        ToolBar toolBar = new ToolBar(
                fontComboBox,
                fontSizeComboBox,
                boldButton,
                italicButton
        );

        VBox vBox = new VBox(toolBar, textArea);
        Scene scene = new Scene(vBox);

        primaryStage.setTitle("Einfacher Texteditor");
        primaryStage.setScene(scene);
        primaryStage.sizeToScene();
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    private void updateFont(TextArea textArea, ComboBox<String> fontComboBox, ComboBox<Double> fontSizeComboBox) {
        String fontName = fontComboBox.getValue();
        double fontSize = fontSizeComboBox.getValue();
        textArea.setFont(Font.font(fontName, fontSize));
    }
}
