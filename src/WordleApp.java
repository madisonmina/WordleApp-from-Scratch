/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Madison Mina
 * Created: 2/5/2025
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
<<<<<<< src/WordleApp.java
import javafx.stage.Stage;
=======
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

import javax.swing.*;
import java.io.File;
import javafx.scene.layout.Background;
import javafx.scene.paint.Color;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import javafx.scene.layout.Background;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Wordle App
 */
public class WordleApp {
    private static int guessCounter = 0;

    @FXML private Button Q, W, E, R, T, Y, U, I, O, P, A, S, D, F, G, H, J, K, L, Z, X, C, V, B, N, M;
    private String referenceWord;
    private User user;
    private int wordGuessCounter;
    private int wordLength = 5;
    private Database database;
    private File vocabList;
    private Stage statStage;
    private List<String> wordList;

    @FXML private VBox window;

    // Create a 2D array to hold all the TextField references
    @FXML private TextField firstOne, firstTwo, firstThree, firstFour, firstFive;
    @FXML private TextField secondOne, secondTwo, secondThree, secondFour, secondFive;
    @FXML private TextField thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive;
    @FXML private TextField fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive;
    @FXML private TextField fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive;
    @FXML private TextField sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive;
    @FXML private Button enterButton, backButton;

    @FXML private Label avgGuesses, mostLetters, mostWords, leastLetters, leastWords;
    @FXML private Label guessLabel, guessDisplay;

    @FXML private Button returns, hintButton, tripleBarButton;

    private final int numCol = 5;
    private final int numRow = 6;
    private List<Button> buttons;
    private final TextField[][] textFields = new TextField[numRow][numCol];

    private final HashMap<Character, Button> letterMap = new HashMap<>();

    private int currentRow = 0;
    private int currentPosition = 0;


    @FXML
    private void initialize() {
        window.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(this::handleKeyBoard);
            }
        });

        window.setOnKeyReleased(this::handleKeyBoard);

        buttons = new ArrayList<>(Arrays.asList(Q, W, E, R, T, Y, U, I, O, P, A,
                S, D, F, G, H, J, K, L, Z, X, C, V, B, N, M));

        List<Character> letters = new ArrayList<>(Arrays.asList('Q', 'W', 'E', 'R', 'T', 'Y',
                'U', 'I', 'O', 'P', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'Z', 'X', 'C',
                'V', 'B', 'N', 'M'));

        for (int i = 0; i < letters.size(); i++) {
            letterMap.put(letters.get(i), buttons.get(i));
        }

        textFields[0] = new TextField[] {firstOne, firstTwo, firstThree, firstFour, firstFive};
        textFields[1] = new TextField[] {secondOne, secondTwo, secondThree, secondFour, secondFive};
        textFields[2] = new TextField[] {thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive};
        textFields[3] = new TextField[] {fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive};
        textFields[4] = new TextField[] {fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive};
        textFields[5] = new TextField[] {sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive};

        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setBackground(Background.fill(Color.LIGHTGRAY));
            }
        }
        for (Button button : buttons) {
            button.setBackground(Background.fill(Color.LIGHTGRAY));
        }
        enterButton.setBackground(Background.fill(Color.LIGHTGRAY));
        backButton.setBackground(Background.fill(Color.LIGHTGRAY));
        vocabList = new File("src", "wordle-official-1.txt");
        wordGuessCounter = 0;
        wordList = new ArrayList<>();
        displayGuesses();
        generateList(vocabList);
        generateReferenceWord();
    }

    /**
     * Displays Stats
     * @return Stats of the User
     */
    public String displayStats() {
        //TODO
        return null;
    }

    @FXML
    private void handleButtonClick(ActionEvent event) {
        if(currentPosition < numCol) {
            Button clickedButton = (Button) event.getSource();
            String letter = clickedButton.getText();

            addLetterToTextField(letter);
        }

    }

    private void addLetterToTextField(String letter) {
        if (currentPosition < numCol) {
            textFields[currentRow][currentPosition].setText(letter);
            currentPosition++;
        }

    }
    @FXML
    private void handleEnterButtonClick() {
        String guess = getWord().toUpperCase();

        if(validateWord(guess)) {
            int[] colors = new int[]{0, 0, 0, 0, 0};
            for (int i = 0; i < wordLength; i++) {
                String letter = guess.substring(i, i + 1);
                if (letter.equals(referenceWord.substring(i, i + 1))) {
                    colors[i] = 2;
                } else if (referenceWord.contains(letter)) {
                    colors[i] = 1;
                }
            }
            for (int i = 0; i < wordLength; i++) {
                if (colors[i] == 0) {
                    textFields[wordGuessCounter][i].setBackground(Background.fill(Color.GRAY));
                } else if (colors[i] == 1) {
                    textFields[wordGuessCounter][i].setBackground(Background.fill(Color.YELLOW));
                } else {
                    textFields[wordGuessCounter][i].setBackground(Background.fill(Color.GREEN));
                }
            }
            setWord(guess);
            usedLetters(guess);
            wordGuessCounter++;
            currentRow++;
            currentPosition = 0;
            if(guess.equals(referenceWord)) {
                winAndReset();
            }
            if(currentRow == 6) {
                loseAndReset();
            }
        } else if (guess.length() < 5) {
            showInvalidLengthPopup();
            resetLine();
        } else {
            showInvalidWordPopup();
            resetLine();
        }
    }

    private void handleKeyBoard(KeyEvent event) {
        KeyCode keyCode = event.getCode();

        switch (keyCode) {
            case ENTER -> handleEnterButtonClick();
            case BACK_SPACE -> handleBackButtonClick();
            default -> {
                String letter = event.getCode().getChar();
                if (letter.matches("[a-zA-Z]") && currentPosition < 5) {
                    System.out.println(letter);
                    addLetterToTextField(letter);
                }
            }
        }
    }


    private void resetLine() {
        for (TextField textField : textFields[currentRow]) {
            textField.setText("");
        }
        currentPosition = 0;
    }

    private void handleKeyBoard(KeyEvent event) {
        KeyCode keyCode = event.getCode();

        switch (keyCode) {
            case ENTER -> handleEnterButtonClick();
            case BACK_SPACE -> handleBackButtonClick();
            default -> {
                String letter = event.getCode().getChar();
                if (letter.matches("[a-zA-Z]") && currentPosition < 5) {
                    System.out.println(letter);
                    addLetterToTextField(letter);
                }
            }
        }
    }

    private void resetLine() {
        for (TextField textField : textFields[currentRow]) {
            textField.setText("");
        }
        currentPosition = 0;
    }

    private void showInvalidWordPopup() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Word");
        alert.setHeaderText(null);
        String message = "The word you entered is not in the selected dictionary. \n" +
                "Please try again.";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        alert.showAndWait();
    }
    private void showInvalidLengthPopup() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Word Length");
        alert.setHeaderText(null);
        String message = "The word you entered is not a valid length. \n" +
                "Please enter a " + wordLength + "-letter word.";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        alert.showAndWait();
    }

    @FXML
    private void handleBackButtonClick() {
        if (currentPosition > 0) {
            currentPosition--;
            textFields[currentRow][currentPosition].setText("");
        }
    }

    /**
     * Generates the List of possible words in the provided Dictionary
     * @param vocabList File path of the Dictionary
     */
    private void generateList(File vocabList) {
        try(Scanner reader = new Scanner(vocabList)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                line = line.toUpperCase();
                if(!line.isEmpty()) {
                    wordList.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found");
        }
    }

    /**
     * Generates a word for the Wordle round
     */
    private void generateReferenceWord() {
        Random random = new Random();
        int randomNumber = random.nextInt(wordList.size());
        referenceWord = wordList.get(randomNumber);
        System.out.println(referenceWord);
    }
    @FXML
    private void openWindow () {
            try {
                if (statStage == null) {
                    Parent stat = FXMLLoader.load(this.getClass().getResource("User States.fxml"));
                    statStage = new Stage();
                    statStage.setTitle("Stats");
                    statStage.setScene(new Scene(stat));
                    statStage.setOnCloseRequest(e -> statStage = null );
                }
                statStage.show();;
                statStage.toFront();

            } catch (IOException e) {
                e.printStackTrace();
            }
    }

    /**
     * Gets the letters from the Guess and turns it into a word
     * @return the word from the User's guess
     */
    public String getWord() {
        String guess = "";
        for(int i = 0; i < wordLength; i++) {
            guess += textFields[wordGuessCounter][i].getText();
        }
        return guess;
    }

    /**
     * Sets the word
     * @param word word to be set
     */
    public void setWord(String word) {
        for(int i = 0; i < wordLength; i++) {
            textFields[wordGuessCounter][i].setText(word.substring(i, i+1));
        }
    }

    /**
     * Shows the letters associated to the reference word
     * @param word word guessed by the User
     */
    public void usedLetters(String word) {
        for (int i = 0; i < wordLength; i++) {
            String letter = word.substring(i, i + 1);
            if (letter.equals(referenceWord.substring(i, i + 1))) {
                textFields[wordGuessCounter][i].setBackground(Background.fill(Color.GREEN));
                letterMap.get(letter.charAt(0)).setBackground(Background.fill(Color.GREEN));
            } else if (referenceWord.contains(letter)) {
                textFields[wordGuessCounter][i].setBackground(Background.fill(Color.YELLOW));
                letterMap.get(letter.charAt(0)).setBackground(Background.fill(Color.YELLOW));
            } else {
                textFields[wordGuessCounter][i].setBackground(Background.fill(Color.GRAY));
                letterMap.get(letter.charAt(0)).setBackground(Background.fill(Color.GRAY));
            }
        }
    }

    /**
     * Validates that the word exists
     * @param word Word guessed by User
     * @return true if the word exists
     */
    public boolean validateWord(String word) {
        if(isInList(word)) {
            guessCounter++;
            displayGuesses();
            return true;
        }
        return false;
    }

    /**
     * Displays the number of Guesses
     */
    public void displayGuesses() {
        guessDisplay.setText(String.valueOf(guessCounter));
    }

    /**
     * Verifies that the word exists
     * @param guessedWord word guessed by user
     * @return true if word exists in the list
     */
    public boolean isInList(String guessedWord) {
        return wordList.contains(guessedWord);
    }

    /**
     * Winner Method
     * Called when correct guess has been made
     * Displays A Winner Window
     * Resets the Game
     */
    public void winAndReset() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Congratulations!");
        alert.setHeaderText(null);
        String message = "You guessed the word correctly!\n" +
                "Play again?";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");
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
    public void loseAndReset() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("You Lost!");
        alert.setHeaderText(null);
        String message = "The world was " + referenceWord + ". \n" +
                "Play again?";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);

        alert.showAndWait();
        reset();
    }

    /**
     * Resets the Wordle Game
     */
    public void reset() {
        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setText("");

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

    public void winAndReset() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Congratulations!");
        alert.setHeaderText(null);
        alert.setContentText("You guessed the word correctly!");
        alert.showAndWait();
        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setText("");

            }
        }
        currentPosition = 0;
        currentRow = 0;
        guessCounter = 0;
        displayGuesses();
        initialize();
    }
    public void loseAndReset() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(null);
        alert.setHeaderText(null);
        alert.setContentText("You Lost! Want to play again?");
        alert.showAndWait();
        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setText("");

            }
        }
        currentPosition = 0;
        currentRow = 0;
        guessCounter = 0;
        displayGuesses();
        initialize();
    }
}
