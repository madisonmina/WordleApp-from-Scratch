/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.scene.control.TextField;
import javafx.util.Duration;

import java.util.ArrayList;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class WordleApp.WordleApp.Animations Purpose: WordleApp.WordleApp.Animations class
 *
 * @author vanget
 * @version created on 4/9/2025 5:20 PM
 */
public class Animations {
    static void wrongAnimation(TextField[] row) {
        for (TextField textField : row) {
            TranslateTransition shake = new TranslateTransition(Duration.millis(50), textField);
            shake.setByX(10);
            shake.setCycleCount(6);
            shake.setAutoReverse(true);
            shake.play();
        }
    }

    static void flipAnimation(TextField[] row) {
        Timeline timeline = new Timeline();
        double delay = 0;
        for (TextField textField : row) {
            RotateTransition rotateTransition = new RotateTransition();
            rotateTransition.setNode(textField);
            rotateTransition.setByAngle(360);
            rotateTransition.setAxis(javafx.geometry.Point3D.ZERO.add(1, 0, 0));
            rotateTransition.setCycleCount(1);
            rotateTransition.setDuration(Duration.seconds(0.7));
            rotateTransition.setAutoReverse(false);

            KeyFrame keyFrame = new KeyFrame(Duration.seconds(delay), e -> rotateTransition.play());
            timeline.getKeyFrames().add(keyFrame);
            delay += 0.2;
        }
        timeline.play();
    }

    static void colorAnimation(TextField[] row, ArrayList<String> colors) {
        Timeline timeline = new Timeline();
        double delay = 0;

        for (int i = 0; i < row.length; i++) {
            TextField textField = row[i];
            String color = colors.get(i);

            KeyFrame keyFrame = new KeyFrame(Duration.seconds(delay), event -> {
                textField.setStyle("-fx-background-color: " + color + ";");
            });
            timeline.getKeyFrames().add(keyFrame);
            delay += 0.25; // Increment delay for each TextField
        }

        timeline.play();
    }
}
