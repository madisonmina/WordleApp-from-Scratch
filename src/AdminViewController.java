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
    WordleApp wordleApp = new WordleApp();
    Stage stage = new Stage();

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


    @FXML
    public void initialize() {
        //Find and set the most used letters.
        Map<Character, Integer> mostGuessedLetters =
                getTopNElements(StartScreenController.ultimaData.getGuessedLetters(), 5);
        for (Map.Entry<Character, Integer> entry : mostGuessedLetters.entrySet()) {
            String key = String.valueOf(entry.getKey());
            Integer value = entry.getValue();
            adminMostGuessedLetters.getItems().add(key + " : "  + value);
        }

        //Find and set the least used letters
        Map<Character, Integer> leastGuessedLetters =
                getBottomNElements(StartScreenController.ultimaData.getGuessedLetters(), 5);
        for (Map.Entry<Character, Integer> entry : leastGuessedLetters.entrySet()) {
            String key = String.valueOf(entry.getKey());
            Integer value = entry.getValue();
            adminLeastGuessedLetters.getItems().add(key + " : "  + value);
        }
        
        adminMostGuessedWords.getItems().addAll(StartScreenController.ultimaData.getTopThreeGuessedWords());
        adminLeastGuessedWords.getItems().addAll(StartScreenController.ultimaData.getBottomThreeGuessedWords());
        vocabFileInput.setText(wordleApp.getVocab());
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
        Administrator vocabController = new Administrator(stage, wordleApp);
        vocabController.changeVocab();
        vocabFileInput.setText(wordleApp.getVocab());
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
