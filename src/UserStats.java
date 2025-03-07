import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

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
	private HashMap<Character, Integer> letterUsage;
	static ArrayList<Integer> guess = new ArrayList<>();

	@FXML private Label avgGuesses;
	@FXML private Label mostLetters;
	@FXML private Label mostWords;
	@FXML private Label leastLetters;
	@FXML private Label leastWords;
	@FXML private Button returns;

	@FXML
	public void initialize() {
		updateAverageLabel();
	}

	public static void openWindows() {
		if (statStage != null) {
			statStage.toFront(); // Bring it to front if already open
			return;
		}
		try {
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
	public void close(){
		if (statStage != null) {
			statStage.close();
			statStage = null; // Ensure reference is cleared
		}
	}
	public UserStats(){
		letterUsage = new HashMap<>();
	}

	public void calculateAverage(int count) {
		// Assuming guess is a static list that stores guesses per game
		guess.add(count);
		int total = 0;
		for (int num : guess) {
			total += num;
		}
		int average = total / guess.size();  // Calculate average

		Platform.runLater(() -> {
			if (avgGuesses != null) {
				avgGuesses.setText(String.valueOf(average));
			}
		});
	}

	private void updateAverageLabel() {
		if (!guess.isEmpty()) {
			int total = 0;
			for (int num : guess) {
				total += num;
			}
			int average = total / guess.size();
			avgGuesses.setText(String.valueOf(average));
		}
	}


	public static UserStats getInstance() {
		if (instance == null) {
			instance = new UserStats();
		}
		return instance;
	}

}