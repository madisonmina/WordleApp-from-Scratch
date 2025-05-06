/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class Administrator
 * Name: Group 5
 * Created 2/14/2025
 */

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

import javafx.stage.FileChooser;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class Administrator Purpose: Administrator class extending WordleApp.User
 *
 * @author Josiah R.
 * @version created on 2/14/2025 10:10 AM
 */
public class Administrator extends User {
    private File vocabFile;
    private Stage stage;
    private WordleApp wordleApp;

    /**
     * Constructor for Administrator class
     * @param stage
     * @param wordleApp
     */
    public Administrator(Stage stage, WordleApp wordleApp) {
        this.stage = stage; // Store the stage reference
        this.wordleApp = wordleApp; //store the wordleApp reference
    }
    /**
     * Method to change the vocab file used with fileChooser
     * @author reinholzj
     */
    public void changeVocab() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a File");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt"));

        File selectedFile = fileChooser.showOpenDialog(stage);
        if (selectedFile != null) {
            try (InputStream inputStream = new FileInputStream(selectedFile)) {
                Vocabulary.changeVocab(wordleApp, inputStream, selectedFile.getName());
            } catch (IOException e) {
                System.out.println("Failed to load selected file: " + e.getMessage());
            }
        }
    }

    public Administrator(Stage stage) {
        this.stage = stage;
    }

    static void setWordleApp(WordleApp app) {
        wordleApp = app;
    }

    /**
     * Loads admintools window with the AdimViewWindwow.fxml. Set up the scene
     * and the close request
     * @throws IOException
     */
    public static void loadTools() throws IOException {
        Parent stat = FXMLLoader.load(Objects.requireNonNull(UserStats.class.getResource("fxml_files/AdminViewWindow.fxml")));
        final Stage[] statStage = {new Stage()};
        statStage[0].setTitle("Admin Tools");
        statStage[0].setScene(new Scene(stat));
        statStage[0].setOnCloseRequest(e -> statStage[0] = null);
        statStage[0].show();
        statStage[0].toFront();
    }
}
