/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class JUnitTests
 * Name: vanget
 * Created 4/9/2025
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class JUnitTests Purpose: Class for all JUnit Tests
 *
 * @author vanget
 * @version created on 4/9/2025 6:27 PM
 */
public class JUnitTests {
    /// JUNIT TEST METHODS ///

    /**
     * JUnit Test Method Created Solely for Generating a Vocab List.
     * Removed of JavaFX elements
     *
     * @param vocabList File path of the Dictionary
     */
    public static void generateListTestVer(File vocabList) {
        WordleApp.wordList = new ArrayList<>();
        try (Scanner reader = new Scanner(vocabList)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                line = line.toUpperCase();
                if (!line.isEmpty()) {
                    WordleApp.wordList.add(line);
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
    public static void enterWordTestVer(String word) {
        if(getGuessCounterTestVer() != 6) {
            validateWordTestVer(word);
        }
    }

    /**
     * JUnit Test method that allows the retrieval of the guess counter
     * @return the guess counter
     */
    public static int getGuessCounterTestVer() {
        return WordleApp.guessCounter;
    }

    /**
     * JUnit Test method for validating whether a word exists in the dictionary or not.
     * Removed of JavaFX elements
     *
     * @param word Word guessed by User
     */
    public static void validateWordTestVer(String word) {
        if (WordleApp.isInList(word)) {
            WordleApp.guessCounter++;
        }
    }
}
