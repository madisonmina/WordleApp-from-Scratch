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
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class StartScreenController {

    private File userFile;
    public static User user;
    public static Database ultimaData = new Database();
    public static String USERNAME;

    @FXML
    public Label loggedInAsLabel;

    @FXML
    private void beginWordle(ActionEvent event) throws IOException {
        Parent mainScreen = FXMLLoader.load(getClass().getResource("wordleUI.fxml"));
        Scene scene = new Scene(mainScreen);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Create a popup window to enable the user to login.
     */
    @FXML
    private void handleLoginButton() {
        final String[] userInput = new String[1];
        try {
            //JavaFX Elements
            Stage login = new Stage();
            login.setTitle("Login");
            VBox vbox = new VBox(10);
            vbox.setAlignment(Pos.CENTER);
            vbox.setPadding(new Insets(10));
            Label loginLabel = new Label("Enter your username: ");
            loginLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
            loginLabel.setWrapText(true);
            TextField inputField = new TextField();
            inputField.setPromptText("Type here");
            inputField.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
            Button submitButton = new Button("Submit");
            submitButton.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
            Label errorLabel = new Label();
            errorLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
            errorLabel.setTextFill(Color.RED);

            //'Submit' button functionality
            submitButton.setOnAction(_ -> {
                userInput[0] = inputField.getText().trim();
                userFile = new File("data", userInput[0] + ".txt");
                if (userFile.exists()) {
                    loggedInAsLabel.setText("Logged in as '"  + userInput[0] + "'");
                    loggedInAsLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
                    login.close();
                } else {
                    try {
                        File newFile = new File("data", userInput[0] + ".txt");
                        newFile.createNewFile();
                        System.out.println("New User: " + userInput[0]);
                        loggedInAsLabel.setText("Logged in as '" + userInput[0] + "'");
                        login.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if(userInput[0].equals("admin")){
                    user = new Administrator();
                }

                USERNAME = userInput[0];
                ultimaData.history.getData();
            });

            Scene scene = new Scene(vbox, 300, 300);
            vbox.getChildren().addAll(loginLabel, inputField, submitButton, errorLabel);
            login.setScene(scene);
            login.showAndWait();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
