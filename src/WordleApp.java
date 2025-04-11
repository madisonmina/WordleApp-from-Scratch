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
import java.nio.file.Path;
import java.util.*;

/**
 * Wordle App
 */
public class WordleApp {
    private static int guessCounter = 0;
    private int hintCounter = 2;

    private List<Pair<Character, Integer>> consonants = new ArrayList<>();
    private List<Pair<Character, Integer>> vowels = new ArrayList<>();

    @FXML
    private Button Q, W, E, R, T, Y, U, I, O, P, A, S, D, F, G, H, J, K, L, Z, X, C, V, B, N, M;
    private String referenceWord;
    private User user;
    private int wordGuessCounter;
    private int wordLength = 5;

    //Default file attributes
    private static File vocabFile = new File("data", "wordle-official-1.txt");
    private static String vocab = "wordle-official-1.txt";

    private File logFile;

    private Stage statStage;
    private List<String> wordList;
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

    @FXML private Label avgGuesses, mostLetters, mostWords, leastLetters, leastWords;
    @FXML private Label guessLabel, guessDisplay;

    @FXML
    private Button returns, tripleBarButton;

    @FXML
    private Button adminToolsButton;

    private final Random random = new Random();

    private final int numCol = 5;
    private final int numRow = 6;
    private List<Button> buttons;
    private final TextField[][] textFields = new TextField[numRow][numCol];

    private final HashMap<Character, Button> letterMap = new HashMap<>();
    private final Database database = new Database();
    private final UserStats userStats = new UserStats(database);

    private int currentRow = 0;
    private int currentPosition = 0;
    long startTime;
    long endTime;
    static long bestTime = 0;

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
        wordGuessCounter = 0;
        guessCounter = 0;
        displayGuesses();
        System.out.println(vocabFile);
        //update vocab file if changed. Also set the reference word
        reloadVocabulary(vocabFile);

        userStats.updateMostCommonWords();
        userStats.updateMostCommonLetter();
        userStats.updateLeastGuessedWords();
        userStats.updateLeastCommonLetters();
        userStats.updateTime();

        User user = StartScreenController.user;

        //Initialize a log file if it is null, usually when the program is first ran
        if (logFile == null && actionsLog == null) {
           logFile = new File("data", "log_file.txt");
           actionsLog = new LinkedList<>();
           addActionDone("# START OF NEW WORDLE SESSION #");
           writeToLogFile();
        } else {
            addActionDone("# NEW WORDLE ROUND #");
            writeToLogFile();
        }

        if(user instanceof Administrator) {
            adminToolsButton.setVisible(true);
            adminToolsButton.setOnAction(_ -> AdminViewController.openWindows());
        }
        long startTime = System.currentTimeMillis();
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
        database.history.updateData();
        database.history.getData();
        UserStats.openWindows(database);
    }

    @FXML
    public void exitGame(ActionEvent actionEvent) {
        Stage stage = (Stage) ((javafx.scene.Node) actionEvent.getSource()).getScene().getWindow();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initModality(Modality.WINDOW_MODAL);
        alert.initOwner(stage);
        alert.setTitle("Confirm Exit");
        alert.setHeaderText(null);
        String message = "Are you sure you want to exit? \n" +
                "Confirm to log out and \n" +
                "return to the start screen.";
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
        Database.history.updateData();
    }

    @FXML
    private void handleEnterButtonClick() {
        String guess = getWord().toUpperCase();
        if(validateWord(guess)) {
            String answer = referenceWord;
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
            for (int i = 0; i < wordLength; i++) {
                if (colors[i] == 0) {
                    textFields[currentRow][i].setBackground(Background.fill(Color.GRAY));
                } else if (colors[i] == 1) {
                    textFields[currentRow][i].setBackground(Background.fill(Color.YELLOW));
                } else {
                    textFields[currentRow][i].setBackground(Background.fill(Color.GREEN));
                }
            }
            flipAnimation(textFields[currentRow]);
            usedLetters(guess, colors);
            setWord(guess);
            wordGuessCounter++;
            currentRow++;
            currentPosition = 0;
            if (guess.equals(referenceWord)) {
                winAndReset();
            }
            if (currentRow == 6) {
                loseAndReset();
            }
            database.addWord(guess);
            database.getTopThreeGuessedLetters();
            database.getTopThreeGuessedWords();
            database.getBottomThreeGuessedLetters();
            database.getBottomThreeGuessedWords();
            userStats.updateMostCommonWords();
            userStats.updateMostCommonLetter();
            userStats.updateLeastGuessedWords();
            userStats.updateLeastCommonLetters();

            StartScreenController.ultimaData.addWord(guess);

            //add to log file for admin use
            addActionDone("PRESSED ENTER");
            writeToLogFile();
        } else if (guess.length() < 5) {
            wrongAnimation(textFields[currentRow]);
            showInvalidLengthPopup();
        } else {
            wrongAnimation(textFields[currentRow]);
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
                    addActionDone("PRESSED " + letter);
                    writeToLogFile();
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
        Label popUpLabel = new Label("NOT ENOUGH LETTERS");
        popUpLabel.setTextFill(Color.BLACK); // Set text color
        popUpLabel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; " +
                "-fx-background-color: LIGHTGRAY; -fx-padding: 10;");
        StackPane popUpPane = new StackPane(popUpLabel);
        Scene popUpScene = new Scene(popUpPane, 190, 50);
        Stage popUpStage = new Stage();
        popUpStage.setX(540);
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
        addActionDone("PRESSED BACKSPACE");
        writeToLogFile();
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
        hintsLeft.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
        Button consonant = new Button("Consonant Hint");
        consonant.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
        Button vowel = new Button("Vowel Hint");
        vowel.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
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
            String noMoreHints = "You have used up all of your hints for this round";
            Text noMoreHintsLeft = new Text(noMoreHints);
            noMoreHintsLeft.setStyle("-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 13px; ");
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
                    "' is at index " + consonants.get(rand).getValue();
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
                    "' is at index " + vowels.get(rand).getValue();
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
     * Record an action the user has done on the wordle app to a list
     * @param action label of what the user has done (e.g. "PRESSED ENTER", "PRESSED BACKSPACE")
     */
    private void addActionDone(String action) {
        actionsLog.add(action);
    }

    /**
     * Write every recorded action into a log file
     */
    private void writeToLogFile() {
        try (PrintWriter writer = new PrintWriter(logFile)) {
            for (String action : actionsLog) {
                writer.println(action);
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Error while writing to log file.");
        }
    }

    /**
     * Generates the List of possible words in the provided Dictionary
     *
     * @param vocabList File path of the Dictionary
     */
    private void generateList(File vocabList) {
        try (Scanner reader = new Scanner(vocabList)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                line = line.toUpperCase();
                if (!line.isEmpty()) {
                    wordList.add(line);
                }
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
        startTime = System.currentTimeMillis();
        System.out.println(referenceWord);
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
     */
    public void usedLetters(String word, int[] colors) {
        for (int i = 0; i < wordLength; i++) {
            char letter = word.charAt(i);
            Button button = letterMap.get(letter);
            Background currentBackground = button.getBackground();
            Color currentColor = null;
            if (currentBackground != null && !currentBackground.getFills().isEmpty()) {
                currentColor = (Color) currentBackground.getFills().get(0).getFill();
            }

            if (colors[i] == 2) {
                button.setBackground(Background.fill(Color.GREEN));
            } else if (colors[i] == 1 && currentColor != Color.GREEN) {
                button.setBackground(Background.fill(Color.YELLOW));
            } else if (colors[i] == 0 && currentColor != Color.GREEN && currentColor != Color.YELLOW) {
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

    public void changeVocab(File newVocab) {
        if (newVocab.exists() && newVocab.isFile()) {
            vocabFile = newVocab;
            vocab = newVocab.getName();
        } else {
            System.out.println("Error: New vocabulary file not found.");
        }
    }
    public void reloadVocabulary(File newVocabFile) {
        wordList = new ArrayList<>();
        vocabFile = newVocabFile;
        generateList(vocabFile);
        generateReferenceWord();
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
    public boolean isInList(String guessedWord) {
        return wordList.contains(guessedWord);
    }

    /**
     * Winner Method
     * Called when correct guess has been made
     * Displays A Winner Window
     * Resets the Game
     */
    public void winAndReset() {
        UserStats user = new UserStats();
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
        }
        System.out.println("Time taken: " + bestTime + " ms");
        setTime(bestTime);
        long startTime = System.currentTimeMillis();
        database.addGuesses(guessCounter, 1);
        reset();
    }

    /**
     * Lose Method
     * Called when all 6 guesses have been made
     * Displays A Loser Window
     * Resets the Game
     */
    public void loseAndReset() {
        UserStats user = new UserStats();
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
        }
        System.out.println("Time taken: " + bestTime + " ms");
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
        long startTime = System.currentTimeMillis();
        initialize();
    }
    private void wrongAnimation(TextField[] row) {
        for (TextField textField : row) {
            TranslateTransition shake = new TranslateTransition(Duration.millis(50), textField);
            shake.setByX(10);
            shake.setCycleCount(6);
            shake.setAutoReverse(true);
            shake.play();
        }
    }

    private void flipAnimation(TextField[] row) {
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
    public File getVocabFile() {
        return vocabFile;
    }

    public void setVocabFile(File vocabFile) {
        WordleApp.vocabFile = vocabFile;
    }

    public String getVocab() {return vocab;}

    public void setVocab(String vocab) {
        WordleApp.vocab = vocab;
    }

    public static Long getTime(){return bestTime;}

    public void setTime(long bestTime){
        WordleApp.bestTime = bestTime;
    }



    /// JUNIT TEST METHODS ///



    /**
     * JUnit Test Method Created Solely for Generating a Vocab List.
     * Removed of JavaFX elements
     *
     * @param vocabList File path of the Dictionary
     */
    public void generateListTestVer(File vocabList) {
        wordList = new ArrayList<>();
        try (Scanner reader = new Scanner(vocabList)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                line = line.toUpperCase();
                if (!line.isEmpty()) {
                    wordList.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found");
        }
    }

    /**
     * JUnit Test method that allows entering words without any of the JavaFX elements.
     * @param word the word to enter
     */
    public void enterWordTestVer(String word) {
        if(getGuessCounterTestVer() != 6) {
            validateWordTestVer(word);
        }
    }

    /**
     * JUnit Test method that allows the retrieval of the guess counter
     * @return the guess counter
     */
    public int getGuessCounterTestVer() {
        return guessCounter;
    }

    /**
     * JUnit Test method for validating whether a word exists in the dictionary or not.
     * Removed of JavaFX elements
     *
     * @param word Word guessed by User
     */
    public void validateWordTestVer(String word) {
        if (isInList(word)) {
            guessCounter++;
        }
    }

}
