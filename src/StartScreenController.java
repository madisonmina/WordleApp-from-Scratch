/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

/**
 * Start Screen Controller Class
 */
public class StartScreenController {

    private File userFile;
//    private WordleApp wordleApp;

    public static User user;
    public static Database ultimaData = Database.getInstance();
    public static String USERNAME;

    @FXML
    private Label loggedInAsLabel;

    /**
     * Method calls the wordleUI.fxml and catches any IOExceptions. Happens when the
     * Wordle button is pressed.
     * @param event the action event when begin wordle button is pressed.
     */
    @FXML
    private void beginWordle(ActionEvent event) {
        try {
            Parent mainScreen = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/fxml_files/wordleUI.fxml")));
            Scene scene = new Scene(mainScreen);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {

            StringBuilder sb = new StringBuilder();
            sb.append(e).append("\n");
            for (StackTraceElement element : e.getStackTrace()) {
                sb.append("    at ").append(element.toString()).append("\n");
            }
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("An error occurred");

            TextArea textArea = new TextArea(sb.toString());
            textArea.setEditable(false);
            textArea.setWrapText(true);
            textArea.setMaxWidth(Double.MAX_VALUE);
            textArea.setMaxHeight(Double.MAX_VALUE);

            GridPane.setVgrow(textArea, Priority.ALWAYS);
            GridPane.setHgrow(textArea, Priority.ALWAYS);

            GridPane contentPane = new GridPane();
            contentPane.setMaxWidth(Double.MAX_VALUE);
            contentPane.add(textArea, 0, 0);

            alert.getDialogPane().setContent(contentPane);
            alert.showAndWait();
        }
    }

    /**
     * Method calls the Numberle.fxml and catches any IOExceptions. Happens when the
     * Numberle button is pressed.
     * @param event the action event when begin numberle button is pressed.
     */
    @FXML
    private void beginNumberle(ActionEvent event)  {
        try {
            Parent mainScreen = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/fxml_files/Numberle.fxml")));
            Scene scene = new Scene(mainScreen);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error While Transitioning to Numberle Screen");
        }
    }

    public void setWordleApp(WordleApp wordleApp) {
//        this.wordleApp = wordleApp;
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
                String username = inputField.getText().trim();
                userInput[0] = username;
                System.out.println("USERNAME: " + username);
                if (username.isEmpty()) {
                    errorLabel.setText("Username cannot be empty.");
                    return;
                }
                userFile = new File("data", username + ".txt");
                if (userFile.exists()) {
                    loggedInAsLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
                    loggedInAsLabel.setText("Logged in as '" + username + "'");
                    login.close();
                } else {
                    errorLabel.setText("User does not exist.");
                    errorLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
                    try {
                        ultimaData.resetMaps();
                        File newFile = new File("resources", userInput[0] + ".txt");
//                        newFile.createNewFile();
                        System.out.println("New User: " + userInput[0]);
                        loggedInAsLabel.setText("Logged in as '" + userInput[0] + "'");
                        login.close();
                    } catch (Exception e) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(e.toString()).append("\n");
                        for (StackTraceElement element : e.getStackTrace()) {
                            sb.append("    at ").append(element.toString()).append("\n");
                        }

                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setHeaderText("An error occurred");

                        TextArea textArea = new TextArea(sb.toString());
                        textArea.setEditable(false);
                        textArea.setWrapText(true);
                        textArea.setMaxWidth(Double.MAX_VALUE);
                        textArea.setMaxHeight(Double.MAX_VALUE);

                        GridPane.setVgrow(textArea, Priority.ALWAYS);
                        GridPane.setHgrow(textArea, Priority.ALWAYS);

                        GridPane contentPane = new GridPane();
                        contentPane.setMaxWidth(Double.MAX_VALUE);
                        contentPane.add(textArea, 0, 0);

                        alert.getDialogPane().setContent(contentPane);
                        alert.showAndWait();
                    }
                }
                if ("admin".equals(username)) {
                    Stage currentStage = (Stage) loggedInAsLabel.getScene().getWindow();
                    user = new Administrator(currentStage);
                }

                USERNAME = userInput[0];
                Database.history.getData();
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
