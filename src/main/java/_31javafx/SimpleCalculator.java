package _31javafx;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SimpleCalculator extends Application {

    public static final String OPERATORS_REGEX = "[-+*/]";
    private static final String[][] BUTTON_LABELS = {
            {"7", "8", "9", "+"},
            {"4", "5", "6", "-"},
            {"1", "2", "3", "*"},
            {"0", ".", "/", "="}
    };

    private double register = 0.0;
    private String operator = "";
    private String lastOperator = "";

    private TextField display;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        display = new TextField("0.0");
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 12pt;");
        display.setEditable(false);

        GridPane gridPane = new GridPane();

        for (int i = 0; i < BUTTON_LABELS.length; i++) {
            for (int j = 0; j < BUTTON_LABELS[i].length; j++) {
                Button button = new Button(BUTTON_LABELS[i][j]);
                button.setStyle("-fx-font-size: 18pt;");
                button.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                gridPane.add(button, j, i + 1);
                button.setOnAction(e -> handleButtonAction(((Button) e.getSource()).getText()));
            }
        }

        GridPane.setColumnSpan(display, BUTTON_LABELS[0].length);

        gridPane.add(display, 0, 0);

        Scene scene = new Scene(gridPane, 250, 300);

        primaryStage.setTitle("SimpleCalculatorFX");
        primaryStage.setScene(scene);
        primaryStage.sizeToScene();
        primaryStage.setResizable(false);

        primaryStage.show();
    }

    private void handleButtonAction(String text) {
        if (OPERATORS_REGEX.contains(text)) {
            operator = text;
            register = calculateResult();
            display.setText("0.0");
        } else if ("=".equals(text)) {
            register = calculateResult();
            display.setText(String.valueOf(register));
            lastOperator = text;
            operator = "";
        } else {
            if ("0.0".equals(display.getText())) {
                display.setText("");
            }
            display.appendText(text);
        }
    }

    private double calculateResult() {
        if (lastOperator.equals("=")) {
            lastOperator = operator;
            return register;
        }

        return switch (operator) {
            case "+" -> register + Double.parseDouble(display.getText());
            case "-" -> register - Double.parseDouble(display.getText());
            case "*" -> register * Double.parseDouble(display.getText());
            case "/" -> register / Double.parseDouble(display.getText());
            default -> register;
        };
    }

}
