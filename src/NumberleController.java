/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.*;
import java.util.regex.Pattern;

public class NumberleController {
    static int guessCounter;

    private String mathRefEquation;
    private int mathGuessCounter;
    private int currentRow = 0;
    private int currentPosition = 0;

    private final Random random = new Random();

    private final Numberle model = new Numberle();

    private final int mathLength = 8;
    private final int numCol = 8;
    private final int numRow = 6;
    private final TextField[][] textFields = new TextField[numRow][numCol];
    private List<Button> buttons;

    @FXML
    private VBox window;
    @FXML
    private Label guessDisplay;

    @FXML
    private TextField firstOne, firstTwo, firstThree, firstFour, firstFive, firstSix, firstSeven, firstEight;
    @FXML
    private TextField secondOne, secondTwo, secondThree, secondFour, secondFive, secondSix, secondSeven, secondEight;
    @FXML
    private TextField thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive, thirdSix, thirdSeven, thirdEight;
    @FXML
    private TextField fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive, fourthSix, fourthSeven, fourthEight;
    @FXML
    private TextField fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive, fifthSix, fifthSeven, fifthEight;
    @FXML
    private TextField sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive, sixthSix, sixthSeven, sixthEight;

    @FXML
    private Button number_1, number_2, number_3, number_4, number_5, number_6, number_7, number_8, number_9, number_0;

    private final HashMap<Character, Button> mathMap = new HashMap<>();

    @FXML
    private Button addition_symbol, subtraction_symbol, multiplication_symbol, division_symbol, equals_symbol;

    @FXML
    private Button enterButton, backButton;

    @FXML
    public void initialize() {
        window.setOnKeyReleased(this::handleKeyBoard);

        //Set up button elements
        buttons = new ArrayList<>(Arrays.asList(number_1, number_2, number_3, number_4, number_5, number_6, number_7
        , number_8,number_9, number_0, addition_symbol, subtraction_symbol, multiplication_symbol,
                division_symbol, equals_symbol));
        List<Character> math = new ArrayList<>(Arrays.asList('1', '2', '3', '4', '5', '6', '7', '8', '9', '0',
                '+', '-', '*', '/', '='));
        for (int i = 0; i < math.size(); i++) {
            mathMap.put(math.get(i), buttons.get(i));
        }

        textFields[0] = new TextField[] {firstOne, firstTwo, firstThree, firstFour, firstFive,
                firstSix, firstSeven, firstEight};
        textFields[1] = new TextField[] {secondOne, secondTwo, secondThree, secondFour, secondFive,
                secondSix, secondSeven, secondEight};
        textFields[2] = new TextField[] {thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive,
                thirdSix, thirdSeven, thirdEight};
        textFields[3] = new TextField[] {fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive,
                fourthSix, fourthSeven, fourthEight};
        textFields[4] = new TextField[] {fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive,
                fifthSix, fifthSeven, fifthEight};
        textFields[5] = new TextField[] {sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive,
                sixthSix, sixthSeven, sixthEight};

        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setBackground(Background.fill(Color.WHITE));
            }
        }
        for (Button button : buttons) {
            button.setBackground(Background.fill(Color.WHITE));
        }

        enterButton.setBackground(Background.fill(Color.WHITE));
        backButton.setBackground(Background.fill(Color.WHITE));
        mathGuessCounter = 0;
        guessCounter = 0;

        model.generateReferenceEquation();
        mathRefEquation = model.getReferenceEquation();
        System.out.println("Game Equation: " + mathRefEquation);
        displayGuesses();
    }

    private void handleKeyBoard(KeyEvent event) {
        KeyCode keyCode = event.getCode();

        switch (keyCode) {
            case ENTER -> handleEnterButtonClick();
            case BACK_SPACE -> handleBackButtonClick();
            default -> {
                String input = event.getText();
                if (input.matches("[0-9+\\-*/=]") && currentPosition < mathLength) {
                    addLetterToTextField(input);
                }
            }
        }
    }

    private void addLetterToTextField(String letter) {
        if (currentPosition < numCol) {
            textFields[currentRow][currentPosition].setText(letter);
            currentPosition++;
        }
    }

    @FXML
    private void handleButtonClick(ActionEvent event) {
        if (currentPosition < numCol) {
            Button clickedButton = (Button) event.getSource();
            String letter = clickedButton.getText();
            addLetterToTextField(letter);
        }
    }

    @FXML
    private void handleEnterButtonClick() {
        String guess = getEquationGuessed();
        System.out.println(guess);
        if(guess.length() == mathLength) {
            if(model.containsEqualSign(guess)) {
                if(model.isEquationValid(guess)) {
                    String answer = mathRefEquation;
                    int[] colors = new int[] {0, 0, 0, 0, 0, 0, 0, 0};
                    for (int i = 0; i < mathLength; i++) {
                        if (guess.charAt(i) == mathRefEquation.charAt(i)) {
                            colors[i] = 2;
                            answer = answer.substring(0, i) + " " + answer.substring(i + 1);
                        }
                    }
                    for (int i = 0; i < mathLength; i++) {
                        if (colors[i] == 0) {
                            char letter = guess.charAt(i);
                            if (answer.contains(String.valueOf(letter))) {
                                colors[i] = 1;  // Yellow
                                answer = answer.replaceFirst(Pattern.quote(String.valueOf(letter)), " ");
                            }
                        }
                    }
                    for(int i = 0; i < mathLength; i++) {
                        String letter = guess.substring(i, i + 1);
                        if(answer.contains(letter) && colors[i] == 0) {
                            colors[i] = 1;
                            answer = answer.replaceFirst(Pattern.quote(letter), " ");
                        }
                    }
                    ArrayList colorsList = new ArrayList<>();
                    for (int i = 0; i < mathLength; i++) {
                        if (colors[i] == 0) {
                            colorsList.add("GRAY");
                        } else if (colors[i] == 1) {
                            colorsList.add("YELLOW");
                        } else {
                            colorsList.add("GREEN");
                        }
                    }
                    Animations.colorAnimation(textFields[currentRow], colorsList);
                    Animations.flipAnimation(textFields[currentRow]);
                    setEquation(guess);
                    usedElements(guess, colors);
                    mathGuessCounter++;
                    guessCounter++;
                    currentRow++;
                    currentPosition = 0;
                    colorsList.clear();
                    displayGuesses();
                    if (guess.equals(mathRefEquation)) {
                        winAndReset();
                    }
                    if (currentRow == 6) {
                        loseAndReset();
                    }
                } else {
                    Animations.wrongAnimation(textFields[currentRow]);
                    showPopup("NOT EQUAL");
                }
            } else {
                Animations.wrongAnimation(textFields[currentRow]);
                showPopup("NO " + "=" + " SIGN");
            }
        } else {
            Animations.wrongAnimation(textFields[currentRow]);
            showPopup("TOO SHORT.");
        }
    }

    @FXML
    private void handleBackButtonClick() {
        if (currentPosition > 0) {
            currentPosition--;
            textFields[currentRow][currentPosition].setText("");
        }
    }

    /**
     * Gets the elements from the Guess and turns it into an equation
     * @return the equation from the User's guess
     */
    private String getEquationGuessed() {
        String equation = "";
        for (int i = 0; i < mathLength; i++) {
            equation += textFields[mathGuessCounter][i].getText();
        }
        return equation;
    }

    /**
     * Sets the equation on the row the user has guessed in
     * @param equation equation to be set
     */
    private void setEquation(String equation) {
        for (int i = 0; i < mathLength; i++) {
            textFields[mathGuessCounter][i].setText(equation.substring(i, i + 1));
        }
    }

    /**
     * Shows the math operations and symbols associated with the reference
     * equation
     * @param input equation guessed by the User
     * @param colors colors to change
     */
    private void usedElements(String input, int[] colors) {
        for (int i = 0; i < mathLength; i++) {
            char operation = input.charAt(i);
            Button button = mathMap.get(operation);
            Background currentBackground = button.getBackground();
            Color currentColor = null;
            if (currentBackground != null && !currentBackground.getFills().isEmpty()) {
                currentColor = (Color) currentBackground.getFills().getFirst().getFill();
            }

            if (colors[i] == 2) {
                button.setBackground(Background.fill(Color.GREEN));
            } else if (colors[i] == 1 && currentColor != Color.GREEN) {
                button.setBackground(Background.fill(Color.YELLOW));
            } else if (colors[i] == 0 && currentColor != Color.GREEN &&
                    currentColor != Color.YELLOW) {
                button.setBackground(Background.fill(Color.GRAY));
            }
        }
    }

    /**
     * Displays the number of Guesses
     */
    public void displayGuesses() {
        guessDisplay.setText(String.valueOf(mathGuessCounter));
    }

    /**
     * Create a popup telling the game's rules.
     */
    @FXML
    private void infoButtonClick() {
        Label popUpLabel = new Label("""
                The guess is accepted only with the correct equation.
                Each guess must contain one “=”.
                You can only use numbers 0-9 and + - * / = signs.
                The equation must have an integer to the right of the "=".
                Guesses are not commutative (a+b=c and b+a=c are different answers).
                """);
        popUpLabel.setTextFill(Color.BLACK); // Set text color
        popUpLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; " +
                "-fx-background-color: LIGHTGRAY; -fx-padding: 10;");
        StackPane popUpPane = new StackPane(popUpLabel);
        Scene popUpScene = new Scene(popUpPane, 467, 110);
        Stage popUpStage = new Stage();
        popUpStage.setX(557);
        popUpStage.setY(100);
        popUpStage.setScene(popUpScene);
        popUpStage.show();
    }

    private void showPopup(String message) {
        Label popUpLabel = new Label(message);
        popUpLabel.setTextFill(Color.BLACK); // Set text color
        popUpLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; " +
                "-fx-background-color: LIGHTGRAY; -fx-padding: 10;");
        StackPane popUpPane = new StackPane(popUpLabel);
        Scene popUpScene = new Scene(popUpPane, 150, 50);
        Stage popUpStage = new Stage();
        popUpStage.setX(557);
        popUpStage.setY(100);
        popUpStage.setScene(popUpScene);
        popUpStage.show();
        PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
        pause.setOnFinished(_ -> popUpStage.close());
        pause.play();
    }

    /**
     * Winner Method
     * Called when correct guess has been made
     * Displays A Winner Window
     * Resets the Game
     */
    private void winAndReset() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Congratulations!");
        alert.setHeaderText(null);
        String message = "You guessed the equation correctly!\n" +
                "Play again?";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        alert.showAndWait();
        reset();
    }

    /**
     * Lose Method
     * Called when all 6 guesses have been made
     * Displays A Loser Window
     * Resets the Game
     */
    private void loseAndReset() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("You Lost!");
        alert.setHeaderText(null);
        String message = "The equation was " + mathRefEquation + ". \n" +
                "Play again?";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        alert.showAndWait();
        reset();
    }

    /**
     * Resets the Wordle Game
     */
    private void reset() {

        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setText("");
                field.setStyle("");
                field.setBackground(Background.fill(Color.WHITE));
            }
        }

        for (Button button : buttons) {
            button.setBackground(Background.fill(Color.LIGHTGRAY));
        }

        currentPosition = 0;
        currentRow = 0;
        guessCounter = 0;
        displayGuesses();
        initialize();
    }

    @FXML
    private void exitGame(ActionEvent actionEvent) {
        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initModality(Modality.WINDOW_MODAL);
        alert.initOwner(stage);
        alert.setTitle("Confirm Exit");
        alert.setHeaderText(null);
        String message = """
                Are you sure you want to exit?\s
                Confirm to log out and\s
                return to the start screen.""";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("fxml_files/wordleStartScreen.fxml"));
                Scene startScene = new Scene(loader.load());
                stage.setScene(startScene);
                StartScreenController.user = null;
            } catch (IOException e) {
                System.out.println("Exiting Error");
            }
        }
    }
}