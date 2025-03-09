import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class AdminViewController {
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
    public void initialize() {
        //TODO
        //Testing list view containers only - Juan
        char[] letters = {'h', 'e', 'l', 'l', 'o'};
        for(char letter : letters) {
            adminMostGuessedLetters.getItems().add(String.valueOf(letter));
        }
        //Perhaps have everything done in initialize button like setting least/most used letters/words
        //Replace the "wordleUI.fxml" code line in the start screen fxml controller with "AdminViewWindow.fxml" to test

        updateLabel(WordleApp.database.getTopThreeGuessedWords());
    }

    public void adminSubmitButton(ActionEvent actionEvent) {
        //TODO
    }

    public void close(ActionEvent actionEvent) {
        //TODO
    }

    public void updateLabel(List<String> words) {
        adminMostGuessedWords.getItems().addAll(words);
    }




}
