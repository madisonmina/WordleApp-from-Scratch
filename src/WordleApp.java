/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.File;
import javafx.util.Duration;
import javafx.util.Pair;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Wordle App
 */
public class WordleApp {
    //Default file attributes
    static File vocabFile = new File("data", "wordle-official-1.txt");
    static String vocab = "wordle-official-1.txt";

    static long startTime;
    long endTime;
    static long bestTime = 0;
    static int guessCounter = 0;
    static List<String> wordList;

    static String referenceWord;

    private int hintCounter = 2;
    private int wordGuessCounter;
    private int currentRow = 0;
    private int currentPosition = 0;
    private boolean hardMode = false;
    private boolean evilMode = false;
    private List<Button> buttons;

    private final int wordLength = 5;
    private final int numCol = 5;
    private final int numRow = 6;
    private final Random random = new Random();
    private final TextField[][] textFields = new TextField[numRow][numCol];
    private final HashMap<Character, Button> letterMap = new HashMap<>();
    private final Database database = Database.getInstance();
    private final UserStats userStats = new UserStats(database);

    private List<Pair<Character, Integer>> consonants = new ArrayList<>();
    private List<Pair<Character, Integer>> vowels = new ArrayList<>();

    @FXML
    private Button Q, W, E, R, T, Y, U, I, O, P, A, S, D, F, G, H, J, K, L, Z, X, C, V, B, N, M;
    @FXML
    private Button hardModeButton, evilModeButton;
    private User user;

    private File logFile;
    private Stage statStage;
    private List<String> actionsLog;

    @FXML
    private VBox window;

    // Create a 2D array to hold all the TextField references
    @FXML
    private TextField firstOne, firstTwo, firstThree, firstFour, firstFive;
    @FXML
    private TextField secondOne, secondTwo, secondThree, secondFour, secondFive;
    @FXML
    private TextField thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive;
    @FXML
    private TextField fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive;
    @FXML
    private TextField fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive;
    @FXML
    private TextField sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive;
    @FXML
    private Button enterButton, backButton;

    @FXML private Label guessLabel, guessDisplay;

    @FXML
    private Button returns, tripleBarButton;

    @FXML
    private Button adminToolsButton;

    @FXML
    private Button AIButton;

    @FXML
    private void initialize() {

        window.setOnKeyReleased(this::handleKeyBoard);

        buttons = new ArrayList<>(Arrays.asList(Q, W, E, R, T, Y, U, I, O, P, A,
                S, D, F, G, H, J, K, L, Z, X, C, V, B, N, M));

        List<Character> letters = new ArrayList<>(Arrays.asList('Q', 'W', 'E', 'R', 'T', 'Y',
                'U', 'I', 'O', 'P', 'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L', 'Z', 'X', 'C',
                'V', 'B', 'N', 'M'));

        for (int i = 0; i < letters.size(); i++) {
            letterMap.put(letters.get(i), buttons.get(i));
        }

        textFields[0] = new TextField[] {firstOne, firstTwo, firstThree, firstFour, firstFive};
        textFields[1] = new TextField[] {secondOne, secondTwo, secondThree, secondFour, secondFive};
        textFields[2] = new TextField[] {thirdOne, thirdTwo, thirdThree, thirdFour, thirdFive};
        textFields[3] = new TextField[] {fourthOne, fourthTwo, fourthThree, fourthFour, fourthFive};
        textFields[4] = new TextField[] {fifthOne, fifthTwo, fifthThree, fifthFour, fifthFive};
        textFields[5] = new TextField[] {sixthOne, sixthTwo, sixthThree, sixthFour, sixthFive};

        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setBackground(Background.fill(Color.LIGHTGRAY));
            }
        }
        for (Button button : buttons) {
            button.setBackground(Background.fill(Color.LIGHTGRAY));
        }
        enterButton.setBackground(Background.fill(Color.LIGHTGRAY));
        backButton.setBackground(Background.fill(Color.LIGHTGRAY));
        AIButton.setBackground(Background.fill(Color.LIGHTGRAY));
        wordGuessCounter = 0;
        guessCounter = 0;
        displayGuesses();
        // System.out.println(vocabFile);
        //update vocab file if changed. Also set the reference word
        Vocabulary.reloadVocabulary(vocabFile);
        generateLetterLists();
        userStats.updateTime();

        User user = StartScreenController.user;
        evilModeButton.setVisible(true);

        if(user instanceof Administrator) {
            adminToolsButton.setVisible(true);
            adminToolsButton.setOnAction(_ -> AdminViewController.openWindows());
            AIButton.setVisible(true);
            AIButton.setOnAction(_ -> AdminViewController.runAlgorithm(this));
//            evilModeButton.setVisible(true);
        }
        startTime = System.currentTimeMillis();
    }

    @FXML
    private void evilMode(ActionEvent event) {
        Button clickedEvilModeButton = (Button) event.getSource();
        if (!evilMode && !hardMode) {
            clickedEvilModeButton.setBackground(Background.fill(Color.PURPLE));
            clickedEvilModeButton.setTextFill(Color.WHITE);
            evilMode = true;
            reset();
        } else {
            clickedEvilModeButton.setBackground(Background.fill(Color.LIGHTGRAY));
            clickedEvilModeButton.setTextFill(Color.BLACK);
            evilMode = false;
            reset();
        }
    }

    @FXML
    private void hardMode(ActionEvent event) {
        Button clickedHardModeButton = (Button) event.getSource();
        if (!hardMode && !evilMode) {
            clickedHardModeButton.setBackground(Background.fill(Color.MAROON));
            clickedHardModeButton.setTextFill(Color.WHITE);
            hardMode = true;
            reset();
        } else {
            clickedHardModeButton.setBackground(Background.fill(Color.LIGHTGRAY));
            clickedHardModeButton.setTextFill(Color.BLACK);
            hardMode = false;
            reset();
        }
    }

    @FXML
    private void handleButtonClick(ActionEvent event) {
        if (currentPosition < numCol) {
            Button clickedButton = (Button) event.getSource();
            String letter = clickedButton.getText();

            addLetterToTextField(letter);
        }
    }

    private void addLetterToTextField(String letter) {
        if (currentPosition < numCol) {
            textFields[currentRow][currentPosition].setText(letter);
            currentPosition++;
        }
    }

    @FXML
    private void openWindow() {
        UserStats.openWindows(database);
    }

    @FXML
    private void exitGame(ActionEvent actionEvent) {
        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initModality(Modality.WINDOW_MODAL);
        alert.initOwner(stage);
        alert.setTitle("Confirm Exit");
        alert.setHeaderText(null);
        String message = """
                Are you sure you want to exit?\s
                Confirm to log out and\s
                return to the start screen.""";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("wordleStartScreen.fxml"));
                Scene startScene = new Scene(loader.load());
                stage.setScene(startScene);
                StartScreenController.user = null;
                adminToolsButton.setVisible(false);
                userStats.resetGuess();
            } catch (IOException e) {
                System.out.println("Exiting Error");
            }
        }
    }

    @FXML
    public void handleEnterButtonClick() {
        String guess = getWord().toUpperCase();
        if(validateWord(guess)) {
            String answer = referenceWord;
            String realGuess = guess;
            if (evilMode && currentRow == 0) {
                guess = "00000";
            }
            int[] colors = new int[] {0, 0, 0, 0, 0};
            for (int i = 0; i < wordLength; i++) {
                if (guess.charAt(i) == referenceWord.charAt(i)) {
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
            ArrayList colorsList = new ArrayList<>();
            for (int i = 0; i < wordLength; i++) {
                if (colors[i] == 0) {
                    colorsList.add("GRAY");
                } else if (colors[i] == 1) {
                    colorsList.add("YELLOW");
                } else {
                    colorsList.add("GREEN");;
                }

            }
            Animations.colorAnimation(textFields[currentRow], colorsList);
            Animations.flipAnimation(textFields[currentRow]);
            guess = realGuess;
            setWord(guess);
            if (hardMode) {
                resetLine();
            } else {
                usedLetters(guess, colors);
            }
            wordGuessCounter++;
            currentRow++;
            currentPosition = 0;
            colorsList.clear();
            if (guess.equals(referenceWord)) {
                winAndReset();
            }
            if (currentRow == 6) {
                loseAndReset();
            }
            System.out.println("Current Player Data:");
            database.addWord(guess);
            database.getTopThreeGuessedLetters();
            database.getTopThreeGuessedWords();
            database.getBottomThreeGuessedLetters();
            database.getBottomThreeGuessedWords();
            System.out.println("Global Data:");
            StartScreenController.ultimaData.addWord(guess);
        } else if (guess.length() < 5) {
            Animations.wrongAnimation(textFields[currentRow]);
            showInvalidLengthPopup();
        } else {
            Animations.wrongAnimation(textFields[currentRow]);
            showInvalidWordPopup();
        }
    }

    private void handleKeyBoard(KeyEvent event) {
        KeyCode keyCode = event.getCode();

        switch (keyCode) {
            case ENTER -> handleEnterButtonClick();
            case BACK_SPACE -> handleBackButtonClick();
            default -> {
                String letter = event.getCode().getChar();
                if (letter.matches("[a-zA-Z]") && currentPosition < 5) {
                    // System.out.println(letter);
                    addLetterToTextField(letter);
                }
            }
        }
    }

    private void resetLine() {
        for (TextField textField : textFields[currentRow]) {
            textField.setText("");
        }
        currentPosition = 0;
    }

    private void showInvalidWordPopup() {
        Label popUpLabel = new Label("NOT IN WORD LIST");
        popUpLabel.setTextFill(Color.BLACK); // Set text color
        popUpLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; " +
                "-fx-background-color: LIGHTGRAY; -fx-padding: 10;");
        StackPane popUpPane = new StackPane(popUpLabel);
        Scene popUpScene = new Scene(popUpPane, 150, 50);
        Stage popUpStage = new Stage();
        popUpStage.setX(557);
        popUpStage.setY(100);
        popUpStage.setScene(popUpScene);
        popUpStage.show();
        PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
        pause.setOnFinished(_ -> popUpStage.close());
        pause.play();
    }

    private void showInvalidLengthPopup() {
        Label popUpLabel = new Label("INVALID LENGTH");
        popUpLabel.setTextFill(Color.BLACK); // Set text color
        popUpLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; " +
                "-fx-background-color: LIGHTGRAY; -fx-padding: 10;");
        StackPane popUpPane = new StackPane(popUpLabel);
        Scene popUpScene = new Scene(popUpPane, 150, 50);
        Stage popUpStage = new Stage();
        popUpStage.setX(557);
        popUpStage.setY(100);
        popUpStage.setScene(popUpScene);
        popUpStage.show();
        PauseTransition pause = new PauseTransition(Duration.seconds(1.5));
        pause.setOnFinished(_ -> popUpStage.close());
        pause.play();
    }

    @FXML
    private void handleBackButtonClick() {
        if (currentPosition > 0) {
            currentPosition--;
            textFields[currentRow][currentPosition].setText("");
        }
    }

    private void generateLetterLists() {
        vowels = new ArrayList<>();
        consonants = new ArrayList<>();
        char[] chars = referenceWord.toCharArray();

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

    private void updateLetterLists() {
        char[] chars = referenceWord.toCharArray();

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

    @FXML
    private void hintButtonClicked() {
        updateLetterLists();
        Stage hint = new Stage();
        hint.setWidth(300.0);
        hint.setHeight(300.0);

        VBox root = new VBox();

        Text hintsLeft = new Text("You have " + hintCounter + " hints left");
        hintsLeft.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 12px; ");
        Button consonant = new Button("Consonant Hint");
        consonant.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 12px; ");
        Button vowel = new Button("Vowel Hint");
        vowel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 12px; ");
        root.getChildren().addAll(hintsLeft, consonant, vowel);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(30.0);

        Scene hintScene = new Scene(root);

        hint.setTitle("Hint Window");
        hint.setScene(hintScene);
        hint.show();

        HBox hintDisplay = new HBox();
        hintDisplay.setAlignment(Pos.CENTER);

        if (hintCounter > 0) {
            consonant.setOnAction(_ -> getConsonant(hint, hintDisplay));
            vowel.setOnAction(_ -> getVowel(hint, hintDisplay));
        } else {
            String noMoreHints = "You have used up all of your \n" +
                    "hints for this round";
            Text noMoreHintsLeft = new Text(noMoreHints);
            noMoreHintsLeft.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 12px; ");
            hintDisplay.getChildren().add(noMoreHintsLeft);
            Scene noHints = new Scene(hintDisplay);
            hint.setScene(noHints);
            hint.show();
        }
    }

    private void getConsonant(Stage hint, HBox hintDisplay) {
        String consonantString;
        if (!consonants.isEmpty()) {
            --hintCounter;
            int rand = random.nextInt(consonants.size());
            consonantString = "The Consonant '" + consonants.get(rand).getKey() +
                    "' is at Spot " + consonants.get(rand).getValue();
            consonants.remove(rand);
        } else {
            consonantString = "There are no more consonants for this round";
        }

        Text consonantText = new Text(consonantString);
        hintDisplay.getChildren().add(consonantText);
        Scene consonantScene = new Scene(hintDisplay);
        hint.setScene(consonantScene);
        hint.show();
    }

    private void getVowel(Stage hint, HBox hintDisplay) {
        String vowelString;
        if (!vowels.isEmpty()) {
            --hintCounter;
            int rand = random.nextInt(vowels.size());
            vowelString = "The Vowel '" + vowels.get(rand).getKey() +
                    "' is at Spot " + vowels.get(rand).getValue();
            vowels.remove(rand);
        } else {
            vowelString = "There are no more vowels for this round";
        }

        Text vowelText = new Text(vowelString);
        hintDisplay.getChildren().add(vowelText);
        Scene vowelScene = new Scene(hintDisplay);
        hint.setScene(vowelScene);
        hint.show();
    }


    /**
     * Generates the List of possible words in the provided Dictionary
     * @param vocabList File path of the Dictionary
     */
    static void generateList(File vocabList) {
        try (Scanner reader = new Scanner(vocabList)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                line = line.toUpperCase();
                if (!line.isEmpty()) {
                    wordList.add(line);

                }
            }
            try{
                Set<String> exclusions = Files.lines(Paths.get("data/exclusion.txt"))
                        .map(String::toUpperCase)
                        .collect(Collectors.toSet());
                for(int i = 0; i < wordList.size();){
                    if(exclusions.contains(wordList.get(i))){
                        wordList.remove(i);
                    }else{
                        i++;
                    }
                }
            } catch (IOException e) {
                System.out.println("Exclusion File Not Found");
            }
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found");
        }
    }


    /**
     * Generates a word for the Wordle round
     */
    private void generateReferenceWord() {
        Random random = new Random();
        int randomNumber = random.nextInt(wordList.size());
        referenceWord = wordList.get(randomNumber);
        try{
            Set<String> exclusions = Files.lines(Paths.get("data/exclusion.txt"))
                    .map(String::toUpperCase)
                    .collect(Collectors.toSet());
            if(exclusions.contains(referenceWord)){
                generateReferenceWord();
            }else{
                startTime = System.currentTimeMillis();
                System.out.println(referenceWord);
            }
        } catch (IOException e) {
            System.out.println("Exclusions File Not Found");
        }
    }

    /**
     * Gets the letters from the Guess and turns it into a word
     * @return the word from the User's guess
     */
    public String getWord() {
        String guess = "";
        for (int i = 0; i < wordLength; i++) {
            guess += textFields[wordGuessCounter][i].getText();
        }
        return guess;
    }

    /**
     * Sets the word
     * @param word word to be set
     */
    public void setWord(String word) {
        for (int i = 0; i < wordLength; i++) {
            textFields[wordGuessCounter][i].setText(word.substring(i, i + 1));
        }
    }

    /**
     * Shows the letters associated to the reference word
     * @param word word guessed by the User
     * @param colors colors to change
     */
    public void usedLetters(String word, int[] colors) {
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

    /**
     * Validates that the word exists
     *
     * @param word Word guessed by User
     * @return true if the word exists
     */
    public boolean validateWord(String word) {
        if (isInList(word)) {
            guessCounter++;
            displayGuesses();
            return true;
        }
        return false;
    }

    /**
     * Displays the number of Guesses
     */
    public void displayGuesses() {
        guessDisplay.setText(String.valueOf(guessCounter));
    }

    /**
     * Verifies that the word exists
     *
     * @param guessedWord word guessed by user
     * @return true if word exists in the list
     */
    public static boolean isInList(String guessedWord) {
        return wordList.contains(guessedWord);
    }

    /**
     * Winner Method
     * Called when correct guess has been made
     * Displays A Winner Window
     * Resets the Game
     */
    public void winAndReset() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Congratulations!");
        alert.setHeaderText(null);
        String message = "You guessed the word correctly!\n" +
                "Play again?";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        alert.showAndWait();
        UserStats stats = UserStats.getInstance(database);
        stats.calculateAverage(guessCounter);
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        if(bestTime == 0 || duration < bestTime){
            bestTime = duration;
            bestTime = bestTime / 1000;
        }
        System.out.println("Time taken: " + bestTime + " s");
        setTime(bestTime);
        reset();
    }

    /**
     * Lose Method
     * Called when all 6 guesses have been made
     * Displays A Loser Window
     * Resets the Game
     */
    public void loseAndReset() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("You Lost!");
        alert.setHeaderText(null);
        String message = "The word was " + referenceWord + ". \n" +
                "Play again?";
        Label content = new Label(message);
        content.setStyle("-fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
        alert.getDialogPane().setContent(content);
        alert.showAndWait();
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        if(bestTime == 0 || duration > bestTime){
            bestTime = duration;
            bestTime = bestTime / 1000;
        }
        System.out.println("Time taken: " + bestTime + " s");
        setTime(bestTime);
        reset();
    }

    /**
     * Resets the Wordle Game
     */
    public void reset() {
        for (TextField[] row : textFields) {
            for (TextField field : row) {
                field.setText("");
            }
        }
        for (Button button : buttons) {
            button.setBackground(Background.fill(Color.LIGHTGRAY));
        }

        currentPosition = 0;
        currentRow = 0;
        guessCounter = 0;
        hintCounter = 2;
        displayGuesses();
        initialize();
    }

    public void fillWord(String word) {
        for(int i = 0; i < wordLength; i++) {
            addLetterToTextField(word.substring(i, i+1));
        }
    }

    public File getVocabFile() {
        return vocabFile;
    }

    public void setVocabFile(File vocabFile) {
        WordleApp.vocabFile = vocabFile;
    }

    public String getVocab() {
        return vocab;
    }

    public void setVocab(String vocab) {
        WordleApp.vocab = vocab;
    }

    public static Long getTime(){
        return bestTime;
    }

    public void setTime(long bestTime){
        WordleApp.bestTime = bestTime;
    }
}
