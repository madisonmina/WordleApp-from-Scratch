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
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.LinkedHashMap;

import java.util.List;

public class AdminViewController {

    private static Stage adminView;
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
            adminView.setOnCloseRequest(e -> adminView = null);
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
    }

    /**
     * Finds and returns the top n elements within a given hashmap based on the value component
     * @param map the hashmap containing the key-value pairs
     * @param amount number of top elements to return from the hashmap
     * @param <K> the parameter type associated with each key. In this context, what game data we're reading,
     * 'String' for word data, 'Character' for letter data.
     * @return a LinkedHashMap that contains the top n elements based on their value component,
     * the hashmap is linked from highest value, to lowest value.
     */
    public <K> LinkedHashMap<K, Integer> getTopNElements(Map<K, Integer> map, int amount) {
        return map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(amount)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, _) -> e1,
                        LinkedHashMap::new
                ));
    }

    /**
     * Finds and returns the bottom n elements within a given hashmap based on the value component
     * @param map the hashmap containing the key-value pairs
     * @param amount number of top elements to return from the hashmap
     * @param <K> the parameter type associated with each key. In this context, what game data we're reading,
     * 'String' for word data, 'Character' for letter data.
     * @return a LinkedHashMap that contains the bottom n elements based on their value component,
     * the hashmap is linked from lowest value, to highest value.
     */
    public <K> LinkedHashMap<K, Integer> getBottomNElements(Map<K, Integer> map, int amount) {
        return map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(amount)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, _) -> e1,
                        LinkedHashMap::new
                ));

    }

}
