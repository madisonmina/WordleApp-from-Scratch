/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.scene.layout.VBox;

import java.io.File;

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
    private File vocabFile = new File("data", "wordle-official-1.txt");
    private String vocab = "wordle-official-1.txt";

    static long startTime;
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
    private HashMap<Character, Button> letterMap;

    private final TextField[][] textFields = new TextField[numRow][numCol];
    private final HashMap<Character, Button> letterMap = new HashMap<>();
    private final Database database = Database.getInstance();
    private final UserStats userStats = new UserStats(database);

    @FXML
    private Button Q, W, E, R, T, Y, U, I, O, P, A, S, D, F, G, H, J, K, L, Z, X, C, V, B, N, M;
    @FXML
    private Button hardModeButton, evilModeButton;
    private User user;

    private File logFile;
    private List<String> actionsLog;

    @FXML
    private VBox window;

    // Create a 2D array to hold all the TextField references
    @FXML
    private HBox firstWord, secondWord, thirdWord, fourthWord, fifthWord, sixthWord;

    @FXML private Label guessDisplay;

    @FXML private Button adminToolsButton;

    @FXML
    private Button AIButton;

    @FXML
    private void initialize() {
        Administrator.setWordleApp(this);
        AdminViewController.setWordleApp(this);
        UserStats.setWordleApp(this);

        window.setOnKeyReleased(this::handleKeyBoard);

        buttons = new ArrayList<>(Arrays.asList(Q, W, E, R, T, Y, U, I, O, P, A,
                S, D, F, G, H, J, K, L, Z, X, C, V, B, N, M));

        letterMap = Hint.generateLetterMap(buttons);
        HBox[] rows = new HBox[]{firstWord, secondWord, thirdWord, fourthWord, fifthWord, sixthWord};

        LetterChanges.initializeTextFields(rows, textFields);
        LetterChanges.resetFields(textFields, buttons);
        wordGuessCounter = 0;
        guessCounter = 0;
        displayGuesses();
        // System.out.println(vocabFile);
        Vocabulary.reloadVocabulary(this, vocabFile);
        Hint.generateLetterLists(this, letterMap);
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
            AIButton.setVisible(true);
            AIButton.setOnAction(_ -> AdminViewController.runAlgorithm(this));
        }
        startTime = System.currentTimeMillis();
    }

    @FXML
    private void evilMode(ActionEvent event) {
        Button clickedEvilModeButton = (Button) event.getSource();
        if (!evilMode) {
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
        if (!hardMode) {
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
        Database.history.updateData();
        Database.history.getData();
        UserStats.openWindows(database);
    }

    @FXML
    private void exitGame(ActionEvent actionEvent) {
        PopUpScreen.exitPopUp(actionEvent, adminToolsButton, userStats);
        Database.history.updateData();
    }

    @FXML
    void handleEnterButtonClick() {
        String guess = getWord().toUpperCase();
        if(validateWord(guess)) {
            String answer = referenceWord;
            int[] colors = LetterChanges.guessedWordColorChanges(this, guess, answer, textFields, currentRow);
            Animations.flipAnimation(textFields[currentRow]);
            setWord(guess);

            if (hardMode) resetLine(); else LetterChanges.usedLetters(guess, colors, letterMap);

            wordGuessCounter++;
            currentRow++;
            currentPosition = 0;

            if (guess.equals(referenceWord)) {
                PopUpScreen.resultAndReset(this, 1, startTime, bestTime);
            }
            if (currentRow == 6) {
                PopUpScreen.resultAndReset(this, 0, startTime, bestTime);
            }

            System.out.println("Current Player Data:");
            database.addWord(guess);
            database.getTopThreeGuessedLetters();
            database.getTopThreeGuessedWords();
            database.getBottomThreeGuessedLetters();
            database.getBottomThreeGuessedWords();

            System.out.println("Global Data:");
            StartScreenController.ultimaData.addWord(guess);

            //add to log file for admin use
            addActionDone("PRESSED ENTER");
            writeToLogFile();
        } else if (guess.length() < 5) {
            Animations.wrongAnimation(textFields[currentRow]);
            PopUpScreen.showInvalidPopUp(0);
        } else {
            Animations.wrongAnimation(textFields[currentRow]);
            PopUpScreen.showInvalidPopUp(1);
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

    @FXML
    private void handleBackButtonClick() {
        if (currentPosition > 0) {
            currentPosition--;
            textFields[currentRow][currentPosition].setText("");
        }
        addActionDone("PRESSED BACKSPACE");
        writeToLogFile();
    }

    @FXML
    private void hintButtonClicked() {
        Hint.updateLetterLists(this, letterMap);
        Hint.displayHint(this);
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
        } catch (FileNotFoundException e) {
            System.out.println("Error while writing to log file.");
        }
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
     * @param guessedWord word guessed by user
     * @return true if word exists in the list
     */
    public static boolean isInList(String guessedWord) {
        return wordList.contains(guessedWord);
    }

    public void setReferenceWord(String word) {
        referenceWord = word;
    }

    public String getReferenceWord() {
        return referenceWord;
    }

    public List<String> getWordList() {
        return wordList;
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

    public void useHint() {
        if (hintCounter != 0) {
            --hintCounter;
        }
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
        this.vocabFile = vocabFile;
    }

    public String getVocab() {
        return vocab;
    }

    public void setVocab(String vocab) {
        this.vocab = vocab;
    }

    public Long getTime(){
        return bestTime;
    }

    public void setTime(long time){
        bestTime = time;
    }

    public int getHintCounter() {
        return hintCounter;
    }

    public Database getDataBase() {
        return database;
    }
}