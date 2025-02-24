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
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReference;

public class WordleApp {
    static int guessCounter = 0;
    private String referenceWord;
    private User user;
    private int wordGuessCounter;
    private int wordLength = 5;
    private Database database;
    private File vocabList;
    private Stage statStage;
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
        textFields[0] = new TextField[] {firstOne, firstTwo, firstThree, firstFour, firstFive};
        textFields[1] = new TextField[] {secondOne, secondTwo, secondThree, secondFour, secondFive};
        textFields[2] = new TextField[] {thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive};
        textFields[3] = new TextField[] {fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive};
        textFields[4] = new TextField[] {fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive};
        textFields[5] = new TextField[] {sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive};

        vocabList = new File("src", "wordle-official-1 (1).txt");
        wordGuessCounter = 0;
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
    @FXML
    private void handleEnterButtonClick(ActionEvent event) {
        String guess = getWord();
        if(validateWord(guess)) {
            setWord(guess);
        } else {
            showInvalidWordPopup();
        }
        wordGuessCounter++;
    }

    private void showInvalidWordPopup() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Word");
        alert.setHeaderText(null);
        alert.setContentText("The word you entered is not valid. Please try again.");
        alert.showAndWait();
    }

    @FXML
    private void handleBackButtonClick(ActionEvent event) {
        //TODO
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
        if(isInList(word, vocabList)) {
            guessCounter++;
            displayGuesses();
            return true;
        }
        return false;
    }

    public void displayGuesses() {
       guessDisplay.setText(String.valueOf(guessCounter));
    }

    public boolean isInList(String word, File vocabList) {
        try(Scanner reader = new Scanner(vocabList)) {
            while(reader.hasNextLine()) {
                String line = reader.nextLine();
                if(line.equals(word.toLowerCase())) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("File Not Found");
            alert.setContentText("The Word File was Not Found. Please try again.");
        }
        return false;
    }
}
