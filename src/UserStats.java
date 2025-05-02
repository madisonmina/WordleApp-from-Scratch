/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.*;

/**
 * @author vanget
 * @version 1.0
 * @created 13-Feb-2025 11:14:05 AM
 */
public class UserStats {

    private static WordleApp wordleApp;
    private static UserStats instance;
    private static Stage statStage;
    private HashMap<Character, Integer> letterUsage;
    static ArrayList<Integer> guess = new ArrayList<>();
    private static Database database;

	@FXML private Label avgGuesses;
	@FXML private ListView<String> mostLetters;
	@FXML private ListView<String> mostWords;
	@FXML private ListView<String> leastLetters;
	@FXML private ListView<String> leastWords;
	@FXML private Label time;

	@FXML
	public void initialize() {
		if (database == null) {
			database = Database.getInstance();
		}
		updateAverageLabel();
        updateTime();
		Map<Character, Integer> mostGuessedLetters =
				StartScreenController
						.ultimaData
						.getTopNElements(StartScreenController.ultimaData.getGuessedLetters(), 9);
		for (Map.Entry<Character, Integer> entry : mostGuessedLetters.entrySet()) {
			String key = String.valueOf(entry.getKey());
			Integer value = entry.getValue();
			mostLetters.getItems().add(key + " : "  + value);
		}

		Map<Character, Integer> leastGuessedLetters =
				StartScreenController
						.ultimaData
						.getBottomNElements(StartScreenController.ultimaData.getGuessedLetters(), 9);
		for (Map.Entry<Character, Integer> entry : leastGuessedLetters.entrySet()) {
			String key = String.valueOf(entry.getKey());
			Integer value = entry.getValue();
			leastLetters.getItems().add(key + " : "  + value);
		}
		if(mostWords != null) {
			mostWords.getItems().addAll(StartScreenController.ultimaData.getTopThreeGuessedWords());
		}
		if(leastWords != null) {
			leastWords.getItems().addAll(StartScreenController.ultimaData.getBottomThreeGuessedWords());
		}
	}

    public static void openWindows(Database wordleDatabase) {
        if (statStage != null) {
            statStage.toFront(); // Bring it to front if already open
            database = wordleDatabase;
            return;
        }
        try {
            database = wordleDatabase;
            Parent stat = FXMLLoader.load(Objects.requireNonNull(UserStats.class.getResource("fxml_files/UserStats.fxml")));
            statStage = new Stage();
            statStage.setTitle("Stats");
            statStage.setScene(new Scene(stat));
            statStage.setOnCloseRequest(e -> statStage = null);
            statStage.show();
            statStage.toFront();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        if (statStage != null) {
            statStage.close();
            statStage = null; // Ensure reference is cleared
        }
    }

    public UserStats(Database database) {
        letterUsage = new HashMap<>();
        UserStats.database = database;
    }

    public UserStats() {
        letterUsage = new HashMap<>();
    }

    public void updateTime() {
        if (time != null) {
            System.out.println(wordleApp.getTime());
            time.setText(wordleApp.getTime() + " seconds");
        }
    }

    public void calculateAverage(int count) {
        // Assuming guess is a static list that stores guesses per game
        guess.add(count);
        int total = 0;
        for (int num : guess) {
            total += num;
        }
        int average = total / guess.size();

        Platform.runLater(() -> {
            if (avgGuesses != null) {
                avgGuesses.setText(String.valueOf(average));
            }
        });

    }

    public void updateAverageLabel() {
        if (!guess.isEmpty()) {
            int total = 0;
            for (int num : guess) {
                total += num;
            }
            int average = total / guess.size();
			if (avgGuesses != null) {
				avgGuesses.setText(String.valueOf(average));
			}
        }
    }

    public void resetGuess() {
        guess = new ArrayList<>();
    }

    public static UserStats getInstance(Database database) {
        instance = new UserStats(database);
        return instance;
    }

    static void setWordleApp(WordleApp app) {
        wordleApp = app;
    }
}