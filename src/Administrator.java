/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class Administrator
 * Name: vanget
 * Created 2/14/2025
 */

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;

import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class Administrator Purpose: Administrator class extending User
 *
 * @author vanget
 * @version created on 2/14/2025 10:10 AM
 */
public class Administrator extends User {
    private File vocabFile;
    private Stage stage;
    private WordleApp wordleApp;


    public File autoPickWord() {
        //TODO
        return null;
    }

    public void changeVocab() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));

        File selectedFile = fileChooser.showOpenDialog(stage);
        if (selectedFile != null) {
            wordleApp.setVocabList(new File(String.valueOf(selectedFile)));
        }
    }
    public Administrator(Stage stage, WordleApp wordleApp) {
        this.stage = stage;// Store the stage reference
        this.wordleApp = wordleApp; //store the wordleApp reference
    }

    public static void loadTools() throws IOException {
        Parent stat = FXMLLoader.load(UserStats.class.getResource("AdminViewWindow.fxml"));
        final Stage[] statStage = {new Stage()};
        statStage[0].setTitle("Admin Tools");
        statStage[0].setScene(new Scene(stat));
        statStage[0].setOnCloseRequest(e -> statStage[0] = null);
        statStage[0].show();
        statStage[0].toFront();
    }
}
