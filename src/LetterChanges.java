/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class LetterColorChanges
 * Name: Group 5
 * Created 4/21/2025
 */

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.List;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class LetterColorChanges Purpose: Change the fields related to guess choices
 *
 * @author vanget
 * @version created on 4/21/2025 7:30 PM
 */
public class LetterChanges {
    private static final int wordLength = 5;

    static void initializeTextFields(HBox[] rows, TextField[][] textFields) {

        for (int i = 0; i < rows.length; i++) {
            int j = 0;
            for (Node node : rows[i].getChildren()) {
                if (node instanceof TextField) {
                    textFields[i][j] = (TextField) node;
                    j++;
                }
            }
        }
    }

    static int[] guessedWordColorChanges(WordleApp app, String guess, String answer,
                                        TextField[][] textFields, int currentRow, boolean evilMode) {
        if (evilMode && currentRow == 0) {
            guess = "00000";
        }

        int[] colors = new int[] {0, 0, 0, 0, 0};
        for (int i = 0; i < wordLength; i++) {
            if (guess.charAt(i) == app.getReferenceWord().charAt(i)) {
                colors[i] = 2;
                answer = answer.substring(0, i) + " " + answer.substring(i + 1);
            }
        }
        for (int i = 0; i < wordLength; i++) {
            if (colors[i] == 0) {
                char letter = guess.charAt(i);
                if (answer.contains(String.valueOf(letter))) {
                    colors[i] = 1;  // Yellow
                    answer = answer.replaceFirst(String.valueOf(letter), " ");
                }
            }
        }

        for(int i = 0; i < wordLength; i++) {
            String letter = guess.substring(i, i + 1);
            if(answer.contains(letter) && colors[i] == 0) {
                colors[i] = 1;
                answer = answer.replaceFirst(letter, " ");
            }
        }

        for (int i = 0; i < wordLength; i++) {
            if (colors[i] == 0) {
                textFields[currentRow][i].setBackground(Background.fill(Color.GRAY));
            } else if (colors[i] == 1) {
                textFields[currentRow][i].setBackground(Background.fill(Color.YELLOW));
            } else {
                textFields[currentRow][i].setBackground(Background.fill(Color.GREEN));
            }
        }
        return colors;
    }

    /**
     * Shows the letters associated to the reference word
     * @param word word guessed by the User
     * @param colors colors to change
     */
    static void usedLetters(String word, int[] colors, HashMap<Character, Button> letterMap) {
        for (int i = 0; i < wordLength; i++) {
            char letter = word.charAt(i);
            Button button = letterMap.get(letter);
            Background currentBackground = button.getBackground();
            Color currentColor = null;
            if (currentBackground != null && !currentBackground.getFills().isEmpty()) {
                currentColor = (Color) currentBackground.getFills().getFirst().getFill();
            }

            if (colors[i] == 2) {
                button.setBackground(Background.fill(Color.GREEN));
            } else if (colors[i] == 1 && currentColor != Color.GREEN) {
                button.setBackground(Background.fill(Color.YELLOW));
            } else if (colors[i] == 0 && currentColor != Color.GREEN &&
                    currentColor != Color.YELLOW) {
                button.setBackground(Background.fill(Color.GRAY));
            }
        }
    }

    static void resetFields(TextField[][] textFields, List<Button> buttons) {
        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setBackground(Background.fill(Color.LIGHTGRAY));
            }
        }
        for (Button button : buttons) {
            button.setBackground(Background.fill(Color.LIGHTGRAY));
        }
    }
}
