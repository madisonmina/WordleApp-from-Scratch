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

    private List<Integer> guessesPerGame;
    private int streakCounter;
    private int successGames;
    private int totalGames;
    private static UserStats instance;
    private static Stage statStage;
    private final char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();
    private HashMap<Character, Integer> letterUsage;
    static ArrayList<Integer> guess = new ArrayList<>();
    private static Database database;
    private History history = new History(StartScreenController.USERNAME);

	@FXML private Label avgGuesses;
	@FXML private Label mostLettersLabel;
	@FXML private Label leastLettersLabel;
	@FXML private Label mostWordsLabel;
	@FXML private Label leastWordsLabel;
	@FXML private ListView<String> mostLetters;
	@FXML private ListView<String> mostWords;
	@FXML private ListView<String> leastLetters;
	@FXML private ListView<String> leastWords;
	@FXML private Label time;
	@FXML private Button returns;

	@FXML
	public void initialize() {
		if (database == null) {
			database = Database.getInstance(); // Initialize database if not set
		}
		updateAverageLabel();
//		updateMostCommonWords();
//		updateMostCommonLetter();
//		updateLeastCommonWords();
//		updateLeastCommonLetter();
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
            Parent stat = FXMLLoader.load(UserStats.class.getResource("UserStats.fxml"));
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
        this.database = database;
    }

    public UserStats() {
        letterUsage = new HashMap<>();
    }

    public void updateTime() {
        if (time != null) {
            time.setText(String.valueOf(WordleApp.getTime()) + " seconds");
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

//	public void updateMostCommonWords() {
//		if (mostWords != null) {
//			mostWords.setText(String.valueOf(database.getTopThreeGuessedWords()));
//		}
//
//	}
//	public void updateMostCommonLetter() {
//		if (mostLetters != null) {
//			mostLetters.setText(String.valueOf(database.getTopThreeGuessedLetters()));
//		}
//	}
//	public void updateLeastCommonWords() {
//		if (leastWords != null) {
//			leastWords.setText(String.valueOf(database.getBottomThreeGuessedWords()));
//		}
//	}
//	public void updateLeastCommonLetter() {
//		if (leastLetters != null) {
//			leastLetters.setText(String.valueOf(database.getBottomThreeGuessedLetters()));
//		}
//	}

    public void resetGuess() {
        guess = new ArrayList<>();
    }

    /**
     * Reads in the user statistics such as their win streak, successful games, total games count,
     * and the amount of times each letter was used from their dedicated .txt file.
     * The files will for now be in the following format (as of 2/27 @ 5:00 pm)
     * It is also entirely possible this format of data storing will be scrapped in favor of a more
     * easy, convenient solution. Such as having user information start from zero everytime the
     * application is started up. - Juan
     * #
     * STREAK NUMBER
     * SUCCESSFUL GAMES
     * TOTAL GAMES
     * LETTER COUNT (e.g. 0 0 0 0 1 0 0 1 0 0 0 2 0 0 1 0 0 0 0 0 0 0 0 0 0 1. This represents a user having
     * only typed in 1 (E), 1 (H), 2 (L)s, and 1 (O) [hello]).
     *
     * @param file the txt file to read from.
     */
    public void readPlayerStats(File file) {
        try {
            Scanner reader = new Scanner(file);
            streakCounter = Integer.parseInt(reader.next());
            successGames = Integer.parseInt(reader.next());
            totalGames = Integer.parseInt(reader.next());
            for (int i = 0; i < 26; i++) {
                int amount = Integer.parseInt(reader.next());
                letterUsage.put(Character.toUpperCase(alphabet[i]), amount);
                System.out.println(letterUsage.entrySet());
                letterUsage.put(alphabet[i], amount);
            }
            reader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static UserStats getInstance(Database database) {
        instance = new UserStats(database);
        return instance;
    }

}