package _31javafx;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.regex.Pattern;

/**
 * SimpleCalculator is a JavaFX application that provides a basic calculator functionality.
 * It allows users to perform addition, subtraction, multiplication, and division operations.
 * <p>
 * The calculator displays the result of the current operation on a TextField.
 * It supports input through buttons representing numbers and operators.
 * <p>
 * Usage:
 * - Run the program by calling the main method.
 * - The calculator will open in a new window.
 * - Use the buttons to input numbers and perform operations.
 * - The result will be displayed on the calculator's TextField.
 * <p>
 * Note: This class extends Application, which is a JavaFX base class for UI applications.
 * It overrides the start method to set up the UI components and handle user interactions.
 *
 * @see Application
 */
public class JavaFXCalculator extends Application {

    private static final Pattern OPERATORS_REGEX = Pattern.compile("[-+*/]");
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
        display = createDisplayTextField();

        GridPane gridPane = createGridPane();
        addButtonsToGridPane(gridPane);
        setUpStage(primaryStage, gridPane);

        primaryStage.show();
    }

    /**
     * Creates a display TextField for the application.
     * The display is initially set to "0.0" and is aligned
     * to the center right.
     * The font size is set to 12pt and the TextField is not editable.
     *
     * @return the created display TextField
     */
    @SuppressWarnings("java:S1117")
    private TextField createDisplayTextField() {
        TextField display = new TextField("0.0");
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setStyle("-fx-font-size: 12pt;");
        display.setEditable(false);
        return display;
    }

    /**
     * Creates a GridPane for the application.
     * The display TextField is added to the GridPane with
     * column span set to the length of BUTTON_LABELS[0].
     * The display is added to row 0 and column 0.
     *
     * @return the created GridPane
     */
    private GridPane createGridPane() {
        GridPane gridPane = new GridPane();
        GridPane.setColumnSpan(display, BUTTON_LABELS[0].length);
        gridPane.add(display, 0, 0);
        return gridPane;
    }

    /**
     * Adds buttons to a given GridPane.
     *
     * <p>
     * This method iterates over a 2D array BUTTON_LABELS and creates
     * a Button for each element in the array. Each Button is styled
     * with a font size of 18pt and maximum size set to Double.MAX_VALUE.
     * The Button is then added to the specified GridPane at the
     * corresponding row and column position.
     * </p>
     *
     * <p>
     * Additionally, an action handler is set for each Button. The action
     * handler triggers the method handleButtonAction with the text of
     * the Button as the argument.
     * </p>
     *
     * @param gridPane the GridPane to which buttons will be added
     */
    private void addButtonsToGridPane(GridPane gridPane) {
        for (int i = 0; i < BUTTON_LABELS.length; i++) {
            for (int j = 0; j < BUTTON_LABELS[i].length; j++) {
                Button button = new Button(BUTTON_LABELS[i][j]);
                button.setStyle("-fx-font-size: 18pt;");
                button.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                gridPane.add(button, j, i + 1);
                button.setOnAction(e -> handleButtonAction(((Button) e.getSource()).getText()));
            }
        }
    }

    /**
     * Sets up the primary stage with a given GridPane.
     *
     * <p>
     * This method sets the specified GridPane as the root of the
     * primary stage's Scene. It also sets the title of the primary
     * stage to "FX Calculator", sizes the stage to fit its content,
     * and disables resizing.
     * </p>
     *
     * @param primaryStage the primary stage of the JavaFX application
     * @param gridPane     the GridPane to be set as the root of the scene
     */
    private void setUpStage(Stage primaryStage, GridPane gridPane) {
        Scene scene = new Scene(gridPane);
        primaryStage.setTitle("FX Calculator");
        primaryStage.setScene(scene);
        primaryStage.sizeToScene();
        primaryStage.setResizable(false);
    }

    private void handleButtonAction(String text) {
        if (OPERATORS_REGEX.matcher(text).matches()) {
            // Wenn ein Operator geklickt wird
            setTextOnDisplayAfterOperatorClicked(text);
        } else if ("=".equals(text)) {
            // Wenn der Gleichheitsoperator geklickt wird
            setTextOnDisplayAfterEqualOperatorClicked(text);
        } else {
            // Wenn eine Zahl oder ein Dezimalpunkt geklickt wird
            setTextOnDisplayForOtherButtons(text);
        }
    }

    /**
     * Sets the text on the display after an operator button is clicked.
     *
     * <p>
     * This method sets the specified text as the value of the operator field.
     * It also calculates the result and sets it as the value of the register field.
     * Finally, it sets the display text to "0.0".
     * </p>
     *
     * @param text the text to be set as the value of the operator field
     */
    private void setTextOnDisplayAfterOperatorClicked(String text) {
        // Berechne das Ergebnis der vorherigen Operation
        register = calculateResult();
        
        // Setze den neuen Operator
        operator = text;
        
        // Zeige das Zwischenergebnis an
        display.setText(String.valueOf(register));
        
        // Setze die Anzeige auf 0.0 für die nächste Eingabe
        // und markiere, dass die nächste Ziffer die Anzeige ersetzen soll
        lastOperator = ""; // Zurücksetzen des letzten Operators
        display.setText("0.0");
    }

    /**
     * Sets the text on the display after the equal operator is clicked.
     *
     * <p>
     * This method calculates the result and sets it as the text on the display.
     * It also sets the last operator to the specified text, and clears the operator.
     * </p>
     *
     * @param text the text to be set as the last operator
     */
    private void setTextOnDisplayAfterEqualOperatorClicked(String text) {
        register = calculateResult();
        display.setText(String.valueOf(register));
        lastOperator = text;
        operator = "";
    }

    /**
     * Sets the specified text on the display for the other buttons.
     *
     * <p>
     * This method appends the specified text to the display if the current
     * text on the display is "0.0". Otherwise, it replaces the current text
     * on the display with the specified text.
     * </p>
     *
     * @param text the text to be set on the display
     */
    private void setTextOnDisplayForOtherButtons(String text) {
        // Wenn der Text ein Dezimalpunkt ist, prüfen ob bereits einer vorhanden ist
        if (".".equals(text) && display.getText().contains(".")) {
            return; // Ignoriere weitere Dezimalpunkte
        }
        
        if ("0.0".equals(display.getText())) {
            // Bei der ersten Eingabe nach einem Operator
            if (".".equals(text)) {
                // Wenn der erste Eingabetext ein Dezimalpunkt ist, behalte die führende 0
                display.setText("0");
            } else {
                display.setText("");
            }
        }
        display.appendText(text);
    }

    /**
     * Calculates and returns the result of the operation based on the
     * current state of the calculator.
     *
     * <p>
     * If the last operator applied was "=", the method returns the value
     * stored in the register.
     * </p>
     *
     * <p>
     * Otherwise, the method performs the operation based on the current
     * operator and the value displayed on the calculator's display. The
     * operation is performed by applying a switch statement on the operator.
     * </p>
     *
     * <p>
     * The method supports addition, subtraction, multiplication, and division.
     * For addition, it adds the value in the register to the value displayed
     * on the calculator's display. For subtraction, it subtracts the value on
     * the display from the value in the register. For multiplication, it
     * multiplies the value in the register by the value on the display. For
     * division, it divides the value in the register by the value on the display.
     * </p>
     *
     * @return the calculated result of the operation
     */
    private double calculateResult() {
        double displayValue = Double.parseDouble(display.getText());
        
        // Wenn kein Operator gesetzt ist oder der letzte Operator "=" war
        // und kein neuer Operator gesetzt wurde, gib den Anzeigewert zurück
        if (operator.isEmpty() && !lastOperator.equals("=")) {
            return displayValue;
        }
        
        // Wenn der letzte Operator "=" war und ein neuer Operator gesetzt wurde
        if (lastOperator.equals("=")) {
            lastOperator = operator;
            return register;
        }
        
        // Führe die Berechnung basierend auf dem aktuellen Operator durch
        return switch (operator) {
            case "+" -> register + displayValue;
            case "-" -> register - displayValue;
            case "*" -> register * displayValue;
            case "/" -> displayValue != 0 ? register / displayValue : Double.NaN; // Verhindere Division durch Null
            default -> displayValue; // Wenn kein Operator, gib den Anzeigewert zurück
        };
    }

}
