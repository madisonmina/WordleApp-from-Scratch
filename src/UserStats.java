import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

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
	private static Stage statStage;

	@FXML private Label avgGuesses;
	@FXML private Label mostLetters;
	@FXML private Label mostWords;
	@FXML private Label leastLetters;
	@FXML private Label leastWords;
	@FXML private Button returns;

	public static void openWindows() {
		if (statStage != null) {
			statStage.toFront(); // Bring it to front if already open
			return;
		}
		try {
			Parent stat = FXMLLoader.load(UserStats.class.getResource("User States.fxml"));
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
	public UserStats(){
		//TODO
	}

	public int calculateAverage() {
		//TODO
		return 0;
	}

	public List<Double> calculateStats() {
		//TODO
		return null;
	}

}