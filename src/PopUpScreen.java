/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class EndScreen
 * Name: Group 5
 * Created 4/16/2025
 */

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Optional;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class PopUp CLass Purpose: Display different pop-up screens based on user actions
 *
 * @author Group 5
 * @version created on 4/16/2025 10:16 AM
 */
public class PopUpScreen {
    /**
     * Resets the Game and displays end status of game
     */
    public static void resultAndReset(WordleApp app,int result, long startTime, long bestTime) {
        Alert alert = new Alert(result == 0 ? Alert.AlertType.WARNING : Alert.AlertType.CONFIRMATION);
        alert.setTitle("You " + (result == 0 ? "Lost" : "Won!"));
        String message = "The word was " + app.getReferenceWord() + ". \n" +
                "Play again?";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        alert.showAndWait();
        UserStats stats = UserStats.getInstance(app.getDatabase());
        stats.calculateAverage(app.getHintCounter());
        long endTime = System.currentTimeMillis();
        long duration = (endTime - startTime) / 1000;
        if(bestTime == 0 || duration < bestTime){
            app.setTime(duration);
        }
        System.out.println("Time taken: " + bestTime + " ms");
        app.reset();
    }

    public static void showInvalidPopUp(int errorType) {
        Label popUpLabel = new Label(errorType == 0 ? "NOT ENOUGH LETTERS" : "NOT IN WORDLIST");
        popUpLabel.setTextFill(Color.BLACK); // Set text color
        popUpLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; " +
                "-fx-background-color: LIGHTGRAY; -fx-padding: 10;");
        StackPane popUpPane = new StackPane(popUpLabel);
        Scene popUpScene = new Scene(popUpPane, 190, 50);
        Stage popUpStage = new Stage();
        popUpStage.setX(540);
        popUpStage.setY(100);
        popUpStage.setScene(popUpScene);
        popUpStage.show();
        PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
        pause.setOnFinished(_ -> popUpStage.close());
        pause.play();
    }

    public static void exitPopUp(ActionEvent actionEvent, Button adminToolsButton, UserStats userStats) {
        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initModality(Modality.WINDOW_MODAL);
        alert.initOwner(stage);
        alert.setTitle("Confirm Exit");
        alert.setHeaderText(null);
        String message = """
                Are you sure you want to exit?\s
                Confirm to log out and\s
                return to the start screen.""";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                FXMLLoader loader = new FXMLLoader(PopUpScreen.class.getResource("fxml_files/wordleStartScreen.fxml"));
                Scene startScene = new Scene(loader.load());
                stage.setScene(startScene);
                StartScreenController.user = null;
                adminToolsButton.setVisible(false);
                userStats.resetGuess();

                if (History.getUsername() == null) {
                    Database.resetMaps();
                }
            } catch (IOException e) {
                System.out.println("Exiting Error");
            }
        }
    }
}
