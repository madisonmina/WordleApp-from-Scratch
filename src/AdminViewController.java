
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class AdminViewController {
    static String[] args = new String[1];
    static WordleApp wordleApp;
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
    private final Database database = new Database();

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
            Parent admin = FXMLLoader.load(Objects.requireNonNull(AdminViewController.class.getResource("fxml_files/AdminViewWindow.fxml")));
            adminView = new Stage();
            adminView.setTitle("Administrator");
            adminView.setScene(new Scene(admin));
            adminView.setOnCloseRequest(_ -> adminView = null);
            adminView.show();
            adminView.toFront();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Window Load Error");
            alert.setHeaderText("Failed to Open Admin View");
            alert.setContentText("An error occurred while trying to open the Administrator window.\n\n" + e.getMessage());
            alert.showAndWait();
        }
    }

    public void close() {
        if (adminView != null) {
            adminView.close();
            adminView = null;
        }
    }

    public void adminSubmitButton() {
        Administrator vocabController = new Administrator(stage);
        vocabController.changeVocab();
        vocabFileInput.setText(wordleApp.getVocab());
    }

    public static void runAlgorithm(WordleApp app) {
        try {
            PythonInvoker.setWordleApp(app);
            PythonInvoker.main(args);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Algorithm Error");
            alert.setHeaderText("Failed to Run Algorithm");
            alert.setContentText("An unexpected error occurred while running the algorithm.\n\n" + e.getMessage());
            alert.showAndWait();
        }
    }

    public static void setReferenceWord(String word) {
        args[0] = word;
    }

    static void setWordleApp(WordleApp app) {
        wordleApp = app;
    }
}
