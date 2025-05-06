/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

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
    @FXML
    private TextField exclusionInput;
    @FXML
    private Button exclusionButton;

    private History history = new History(StartScreenController.USERNAME);

    @FXML
    public void initialize() {
        //Find and set the most used letters.
        Map<Character, Integer> mostGuessedLetters =
                StartScreenController
                        .ultimaData
                        .getTopNElements(StartScreenController.ultimaData.getGuessedLetters(), 9);
        for (Map.Entry<Character, Integer> entry : mostGuessedLetters.entrySet()) {
            String key = String.valueOf(entry.getKey());
            Integer value = entry.getValue();
            adminMostGuessedLetters.getItems().add(key + " : "  + value);
        }

        //Find and set the least used letters
        Map<Character, Integer> leastGuessedLetters =
                StartScreenController
                        .ultimaData
                        .getBottomNElements(StartScreenController.ultimaData.getGuessedLetters(), 9);
        for (Map.Entry<Character, Integer> entry : leastGuessedLetters.entrySet()) {
            String key = String.valueOf(entry.getKey());
            Integer value = entry.getValue();
            adminLeastGuessedLetters.getItems().add(key + " : "  + value);
        }

        adminMostGuessedWords.getItems().addAll(StartScreenController.ultimaData.getTopThreeGuessedWords());
        adminLeastGuessedWords.getItems().addAll(StartScreenController.ultimaData.getBottomThreeGuessedWords());
        vocabFileInput.setText(wordleApp.getVocab());
        vocabFileInput.setEditable(false);
        vocabFileInput.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
        vocabFileSubmitButton.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
        exclusionInput.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
        exclusionButton.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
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

    @FXML
    public void adminExcludeButton() throws IOException {
        String word = exclusionInput.getText().trim();
        if(Files.lines(Paths.get("exclusion.txt"))
                .noneMatch(line -> line.equals(word))){
            try {
                FileWriter writer = new FileWriter("exclusion.txt", true);
                writer.write(word + "\n");
                writer.close();
            } catch (IOException e) {
                System.out.println("Text File not Found");
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Failed to exclude word");
                alert.show();
            }
        }
        wordleApp.reset();
    }

    public static void setReferenceWord(String word) {
        args[0] = word;
    }

    static void setWordleApp(WordleApp app) {
        wordleApp = app;
    }
}
