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
<<<<<<< src/WordleApp.java
import javafx.stage.Stage;
=======
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;


import javax.swing.*;
import java.io.File;

import java.io.FileNotFoundException;
import java.io.IOException;

import javafx.scene.layout.Background;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class WordleApp {
    static int guessCounter = 0;
    private String referenceWord;
    private User user;
    private int wordGuessCounter;
    private int wordLength = 5;
    private Database database;
    private File vocabList;
    private Stage statStage;
    private List<String> wordList;

    @FXML private VBox window;
>>>>>>> src/WordleApp.java
    // Create a 2D array to hold all the TextField references
    @FXML private TextField firstOne, firstTwo, firstThree, firstFour, firstFive;
    @FXML private TextField secondOne, secondTwo, secondThree, secondFour, secondFive;
    @FXML private TextField thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive;
    @FXML private TextField fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive;
    @FXML private TextField fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive;
    @FXML private TextField sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive;

    @FXML private Label avgGuesses, mostLetters, mostWords, leastLetters, leastWords;
    @FXML private Label guessLabel, guessDisplay;

    @FXML private Button returns, hintButton, tripleBarButton;

    private TextField[][] textFields = new TextField[6][5];

    private int currentRow = 0;
    private int currentPosition = 0;


    @FXML
    private void initialize() {
        window.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(this::handleKeyBoard);
            }
        });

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
        vocabList = new File("src", "wordle-official-1.txt");
        wordGuessCounter = 0;
        wordList = new ArrayList<>();

        generateList(vocabList);
        generateReferenceWord();
    }

    public String displayStats() {
        //TODO
        return null;
    }

    @FXML
    private void handleButtonClick(ActionEvent event) {
        if(currentPosition < 5) {
            Button clickedButton = (Button) event.getSource();
            String letter = clickedButton.getText();

            addLetterToTextField(letter);
        }

    }

    private void addLetterToTextField(String letter) {
        if (currentPosition < 5) {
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
            if (validateWord(guess)) {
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
                wordGuessCounter++;
                currentRow++;
                currentPosition = 0;
                if (guess.equals(referenceWord)) {
                    resetGame(true);
                }
            } else {
                showInvalidWordPopup();
                resetLine();
            }
            if(currentRow == 6) {
                loseAndReset();
            }
        } else if(guess.length() < 5) {
            showInvalidLengthPopup();
            resetLine();
        } else {
            resetGame(false);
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

    private void showInvalidWordPopup() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Word");
        alert.setHeaderText(null);
        alert.setContentText("The word you entered is not in the selected dictionary. Please try again.");
        alert.showAndWait();
    }
    private void showInvalidLengthPopup() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Word Length");
        alert.setHeaderText(null);
        alert.setContentText("The word you entered is not a valid length. Please enter a 5-letter word.");
        alert.showAndWait();
    }


    @FXML
    private void handleBackButtonClick() {
        if (currentPosition > 0) {
            currentPosition--;
            textFields[currentRow][currentPosition].setText("");
        }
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

    public void generateList(File vocabList) {
        try(Scanner reader = new Scanner(vocabList)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                line = line.toUpperCase();
                if(!line.isEmpty()) {
                    wordList.add(line);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void generateReferenceWord() {
        Random random = new Random();
        int randomNumber = random.nextInt(wordList.size());
        referenceWord = wordList.get(randomNumber);
        System.out.println(referenceWord);
    }


    public String getWord() {
        String guess = "";
        for(int i = 0; i < wordLength; i++) {
            guess += textFields[wordGuessCounter][i].getText();
        }
        return guess;
    }

    public void setWord(String word) {
        for(int i = 0; i < wordLength; i++) {
            textFields[wordGuessCounter][i].setText(word.substring(i, i+1));
        }
    }

    public void usedLetter(String letter) {
        //TODO
    }

    public boolean validateWord(String word) {
        if(isInList(word)) {
            guessCounter++;
            displayGuesses();
            return true;
        }
        return false;
    }

    public void displayGuesses() {
        guessDisplay.setText(String.valueOf(guessCounter));
    }


    public boolean isInList(String guessedWord) {
        for (String word : wordList) {
            if(word.equals(guessedWord)) {
                return true;
            }
        }
        return false;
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
