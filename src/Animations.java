/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class Animations
 * Name: Group 5
 * Created 4/9/2025
 */

import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.scene.control.TextField;
import javafx.util.Duration;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class Animations Purpose: Animations class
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

            KeyFrame keyFrame = new KeyFrame(Duration.seconds(delay), _ -> rotateTransition.play());
            timeline.getKeyFrames().add(keyFrame);
            delay += 0.2;
        }
        timeline.play();
    }
}
