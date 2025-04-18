import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class AdminViewController {
    static String[] args = new String[1];
    WordleApp wordleApp = new WordleApp();
    Stage stage = new Stage();

    static Stage adminView;
    @FXML
    private ListView<String> adminMostGuessedLetters;
    @FXML
    private ListView<String> adminMostGuessedWords;
    @FXML
    private ListView<String> adminLeastGuessedLetters;
    @FXML
    private ListView<String> adminLeastGuessedWords;
    @FXML
    private ListView<String> adminRecommendedWords;
    @FXML
    private TextField vocabFileInput;
    @FXML
    private Button vocabFileSubmitButton;

    private History history = new History(StartScreenController.USERNAME);
    private Database database = new Database();

    @FXML
    public void initialize() {
        updateMostCommonLetter();
        updateLeastCommonLetters();
        updateMostCommonWords();
        updateLeastGuessedWords();

        adminMostGuessedWords.getItems().addAll(StartScreenController.ultimaData.getTopThreeGuessedWords());
        adminLeastGuessedWords.getItems().addAll(StartScreenController.ultimaData.getBottomThreeGuessedWords());
        vocabFileInput.setText(wordleApp.getVocab());
        vocabFileInput.setEditable(false);
        vocabFileInput.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
        vocabFileSubmitButton.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
    }

    public void updateMostCommonWords() {
        if (adminMostGuessedWords != null) {
            adminMostGuessedWords.getItems().add(String.valueOf(database.getTopThreeGuessedWordsADMIN()));
        }

    }
    public void updateMostCommonLetter() {
        if (adminMostGuessedLetters != null) {
            adminMostGuessedLetters.getItems().add(String.valueOf(database.getTopThreeGuessedLettersADMIN()));
        }
    }

    public void updateLeastCommonLetters() {
        if(adminLeastGuessedLetters != null) {
            adminLeastGuessedLetters.getItems().add(String.valueOf(database.getBottomThreeGuessedLettersADMIN()));
        }
    }

    public void updateLeastGuessedWords() {
        if (adminLeastGuessedWords != null) {
            adminLeastGuessedWords.getItems().add(String.valueOf(database.getBottomThreeGuessedWordsADMIN()));
        }
    }

    public static void openWindows() {
        if (adminView != null) {
            adminView.toFront();
            return;
        }
        try {
            Parent admin = FXMLLoader.load(AdminViewController.class.getResource("AdminViewWindow.fxml"));
            adminView = new Stage();
            adminView.setTitle("Administrator");
            adminView.setScene(new Scene(admin));
            adminView.setOnCloseRequest(_ -> adminView = null);
            adminView.show();
            adminView.toFront();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        if (adminView != null) {
            adminView.close();
            adminView = null;
        }
    }

    public void adminSubmitButton(ActionEvent actionEvent) {
        Administrator vocabController = new Administrator(stage, wordleApp);
        vocabController.changeVocab();
        vocabFileInput.setText(wordleApp.getVocab());
    }

    public static void runAlgorithm(WordleApp app) {
        try {
            PythonInvoker.setWordleApp(app);
            PythonInvoker.main(args);
        } catch (Exception e) {
            System.out.println("Error running algorithm");
        }
    }

    public static void setReferenceWord(String word) {
        args[0] = word;
    }

//    public static void sendResults(Map<String, Object> results) {
//        try {
//            System.out.println("Starting sendResults method...");
//            boolean successful = (boolean) results.get("success");
//            int guesses = (int) results.get("attempts");
//            List<String> guessOrder = (List<String>) results.get("guesses");
//
//            System.out.println("Got values: success=" + successful + ", attempts=" + guesses);
//            System.out.println("wordleApp is null? " + (wordleApp == null));
//
//            for(int i = 0; i < guesses; i++) {
//                String word = guessOrder.get(i);
//                System.out.println("About to fill word: " + word);
//                if (wordleApp != null) {
//                    wordleApp.fillWord(word);
//                    System.out.println("Successfully filled word: " + word);
//                } else {
//                    System.out.println("ERROR: Cannot fill word because wordleApp is null");
//                }
//            }
//            System.out.println("Completed sendResults method");
//        } catch (Exception e) {
//            System.out.println("Exception in sendResults: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }

}
