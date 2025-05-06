/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class Hint
 * Name: Group 5
 * Created 4/16/2025
 */

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Pair;

import java.util.*;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class Hint Purpose: handles all the cases needed for asking for a hint
 *
 * @author vanget
 * @version created on 4/16/2025 10:39 AM
 */
public class Hint {
    private static List<Pair<Character, Integer>> consonants = new ArrayList<>();
    private static List<Pair<Character, Integer>> vowels = new ArrayList<>();

    private static final List<Character> letters = new ArrayList<>(Arrays.asList('Q', 'W', 'E', 'R', 'T', 'Y',
            'U', 'I', 'O', 'P', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'Z', 'X', 'C', 'V', 'B', 'N', 'M'));
    private static final Random random = new Random();

    static void displayHint(WordleApp app) {
        Stage hint = new Stage();
        hint.setTitle("Hint Window");
        hint.setWidth(300.0);
        hint.setHeight(200.0); // Adjusted height for centering simplicity

        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20.0);
        root.setPadding(new Insets(20));

        if (app.getHintCounter() > 0) {
            Text hintsLeft = new Text("You have " + app.getHintCounter() + " hints left");
            hintsLeft.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px;");

            Button consonant = new Button("Consonant Hint");
            consonant.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px;");

            Button vowel = new Button("Vowel Hint");
            vowel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px;");

            root.getChildren().addAll(hintsLeft, consonant, vowel);

            HBox hintDisplay = new HBox();
            hintDisplay.setAlignment(Pos.CENTER);

            consonant.setOnAction(_ -> Hint.getHint(app, 0, hint, hintDisplay, consonants));
            vowel.setOnAction(_ -> Hint.getHint(app, 1, hint, hintDisplay, vowels));
        } else {
            String noMoreHints = "No More Hints :(";

            Label noMoreHintsLeft = new Label(noMoreHints);
            noMoreHintsLeft.setWrapText(true);
            noMoreHintsLeft.setMaxWidth(Double.MAX_VALUE);
            noMoreHintsLeft.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; -fx-alignment: center;");
            noMoreHintsLeft.setAlignment(Pos.CENTER);

            root.getChildren().add(noMoreHintsLeft);
        }

        Scene hintScene = new Scene(root);
        hint.setScene(hintScene);
        hint.show();
    }



    static void getHint(WordleApp app, int hintType, Stage hint, HBox hintDisplay, List<Pair<Character, Integer>> hints) {
        String hintString;
        if (!hints.isEmpty()) {
            app.useHint();
            int rand = random.nextInt(hints.size());
            hintString = "The " +(hintType == 0 ? "Constants" : "Vowels")+ " '" + hints.get(rand).getKey() +
                    "' is at Spot " + hints.get(rand).getValue();
            hints.remove(rand);
        } else {
            hintString = "There are no more consonants for this round";
        }

        Text consonantText = new Text(hintString);
        hintDisplay.getChildren().add(consonantText);
        Scene consonantScene = new Scene(hintDisplay);
        hint.setScene(consonantScene);
        hint.show();
    }

    static void generateLetterLists(WordleApp app, HashMap<Character, Button> letterMap) {
        vowels = new ArrayList<>();
        consonants = new ArrayList<>();
        char[] chars = app.getReferenceWord().toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char character = Character.toUpperCase(chars[i]);
            Button letter = letterMap.get(character);
            if ("AEIOU".contains(letter.getText()) && !vowels.contains(new Pair<>(character, i+1))) {
                vowels.add(new Pair<>(character, i+1));
            } else if (!consonants.contains(new Pair<>(character, i+1))) {
                consonants.add(new Pair<>(character, i+1));
            }

        }
    }

    static void updateLetterLists(WordleApp app, HashMap<Character, Button> letterMap) {
        char[] chars = app.getReferenceWord().toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char character = Character.toUpperCase(chars[i]);
            Button letter = letterMap.get(character);
            if (letter.getBackground().equals(Background.fill(Color.GREEN))) {
                if ("AEIOU".contains(letter.getText())) {
                    vowels.remove(new Pair<>(character, i+1));
                } else {
                    consonants.remove(new Pair<>(character, i+1));
                }
            }
        }
    }

    static HashMap<Character, Button> generateLetterMap(List<Button> buttons) {
        HashMap<Character, Button> letterMap = new HashMap<>();
        for (int i = 0; i < letters.size(); i++) {
            letterMap.put(letters.get(i), buttons.get(i));
        }
        return letterMap;
    }
}
