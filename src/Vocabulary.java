/*
 * Course: SWE2410-121
 * Fall 2024-2025
 * File header contains class Vocabulary
 * Name: Group 5
 * Created 4/9/2025
 */

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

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
        generateReferenceWord(app);
    }

    /**
     * Generates a word for the Wordle round
     */
    static void generateReferenceWord(WordleApp app) {
        Random random = new Random();
        int randomNumber = random.nextInt(app.getWordList().size());
        String referenceWord = app.getWordList().get(randomNumber);
        app.setReferenceWord(referenceWord);
        AdminViewController.setReferenceWord(referenceWord);
        try{
            Set<String> exclusions = Files.lines(Paths.get("data/exclusion.txt"))
                    .map(String::toUpperCase)
                    .collect(Collectors.toSet());
            if(exclusions.contains(app.getReferenceWord())){
                generateReferenceWord(app);
            }else{
//                app.setTime(System.currentTimeMillis());
                System.out.println(app.getReferenceWord());
            }
        } catch (IOException e) {
            System.out.println("Exclusions File Not Found");
        }
    }
}
