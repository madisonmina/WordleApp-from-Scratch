/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Madison Mina
 * Created: 2/5/2025
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;


public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull(this.getClass().getResource("/fxml_files/wordleStartScreen.fxml")));
        Scene scene = new Scene(root);
        stage.setTitle("Wordle Game");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
