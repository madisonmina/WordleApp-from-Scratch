/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Juan Otapa-Melgar
 * Created: 2/23/2025
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class StartScreenController {

    @FXML
    private void handleGuestPlayButton(ActionEvent event) throws IOException {
        Parent mainScreen = FXMLLoader.load(getClass().getResource("wordleUI.fxml"));
        Scene scene = new Scene(mainScreen);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    //Login feature WIP
}
