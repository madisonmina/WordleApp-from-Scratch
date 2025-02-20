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
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.File;
import java.util.Arrays;
import java.util.List;

public class WordleApp {
    private String referenceWord;
    private User user;
    private int wordGuessCounter;
    private int wordLength = 5;
    private File vocabList;

    // Create a 2D array to hold all the TextField references
    @FXML private TextField firstOne, firstTwo, firstThree, firstFour, firstFive;
    @FXML private TextField secondOne, secondTwo, secondThree, secondFour, secondFive;
    @FXML private TextField thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive;
    @FXML private TextField fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive;
    @FXML private TextField fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive;
    @FXML private TextField sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive;

    private TextField[][] textFields = new TextField[6][5];

    private int currentRow = 0;
    private int currentPosition = 0;

    @FXML private VBox window;

    @FXML
    private void initialize() {
        // Add a listener to the scene property
        window.sceneProperty().addListener((observable, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(this::handleKeyBoardClick);
            }
        });

        textFields[0] = new TextField[] {firstOne, firstTwo, firstThree, firstFour, firstFive};
        textFields[1] = new TextField[] {secondOne, secondTwo, secondThree, secondFour, secondFive};
        textFields[2] = new TextField[] {thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive};
        textFields[3] = new TextField[] {fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive};
        textFields[4] = new TextField[] {fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive};
        textFields[5] = new TextField[] {sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive};
    }

    public String displayStats() {
        //TODO
        return null;
    }

    @FXML
    private void handleButtonClick(ActionEvent event) {

        Button clickedButton = (Button) event.getSource();
        String letter = clickedButton.getText();

        addLetterToTextField(letter);
    }

    private void addLetterToTextField(String letter) {
        textFields[currentRow][currentPosition].setText(letter);
        currentPosition++;
        if (currentPosition > 4) {
            currentPosition = 0;
            currentRow++;

            if (currentRow > 5) {
                currentRow = 0;
            }
        }
    }

    private void handleKeyBoardClick(KeyEvent event) {
        KeyCode keyCode = event.getCode();

        switch (keyCode) {
            case ENTER -> handleEnterButtonClick();
            case BACK_SPACE -> handleBackButtonClick();
            default -> {
                String letter = event.getCode().getChar();
                if (letter.matches("[a-zA-Z]")) {
                    System.out.println(letter);
                    addLetterToTextField(letter);
                }
            }
        }
    }

    @FXML
    private void handleEnterButtonClick() {
        String guess = getWord();
        if(validateWord(guess)) {
            setWord(guess);
        } else {
            showInvalidWordPopup();
        }

    }
    private void showInvalidWordPopup() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Word");
        alert.setHeaderText(null);
        alert.setContentText("The word you entered is not valid. Please try again.");
        alert.showAndWait();
    }
    @FXML
    private void handleBackButtonClick() {

    }

    public String getWord() {
        String textOne = firstOne.getText();
        String textTwo = firstTwo.getText();
        String textThree = firstThree.getText();
        String textFour = firstFour.getText();
        String textFive = firstFive.getText();
        String guess = textOne + textTwo + textThree + textFour + textFive;
        return guess;
    }

    public void setWord(String word) {
        firstOne.setText(word.substring(0, 1));
        firstTwo.setText(word.substring(1, 2));
        firstThree.setText(word.substring(2, 3));
        firstFour.setText(word.substring(3, 4));
        firstFive.setText(word.substring(4, 5));
    }

    public void usedLetter(String letter) {
        //TODO
    }

    public boolean validateWord(String word) {
        if(isInList(word, vocabList)) {
            return true;
        }
        return false;
    }

    public boolean isInList(String word, File vocabList) {
        //TODO
        return false;
    }
}
