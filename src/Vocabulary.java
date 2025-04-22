/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class Vocabulary
 * Name: Group 5
 * Created 4/9/2025
 */

import java.io.File;
import java.util.ArrayList;
import java.util.Random;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class Vocabulary Purpose: Store all methods for Vocabulary
 *
 * @author Group 5
 * @version created on 4/9/2025 6:38 PM
 */
public class Vocabulary {
    /**
     * Changes the current Vocabulary File
     * @param newVocab New Vocabulary File to Use
     */
    public static void changeVocab(WordleApp app, File newVocab) {
        if (newVocab.exists() && newVocab.isFile()) {
            app.setVocabFile(newVocab);
            app.setVocab(newVocab.getName());
            app.reset();
        } else {
            System.out.println("Error: New vocabulary file not found.");
        }
    }

    /**
     * Reloads the Vocabulary File
     * @param newVocabFile the new vocabulary file to use
     */
    public static void reloadVocabulary(WordleApp app, File newVocabFile) {
        WordleApp.wordList = new ArrayList<>();
        app.setVocabFile(newVocabFile);
        WordleApp.generateList(app.getVocabFile());
        generateReferenceWord();
    }

    /**
     * Generates a word for the Wordle round
     */
    static void generateReferenceWord() {
        Random random = new Random();
        int randomNumber = random.nextInt(WordleApp.wordList.size());
        WordleApp.referenceWord = WordleApp.wordList.get(randomNumber);
        WordleApp.startTime = System.currentTimeMillis();
        AdminViewController.setReferenceWord(WordleApp.referenceWord);
        System.out.println(WordleApp.referenceWord);
    }
}
