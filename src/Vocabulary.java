import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Course SWE2410-121
 * Fall 2024-2025
 * Class WordleApp.Vocabulary Purpose: Store all methods for WordleApp.Vocabulary
 *
 * @author Group 5
 * @version created on 4/9/2025 6:38 PM
 */
public class Vocabulary {
    /**
     * Changes the current WordleApp.Vocabulary File
     * @param newVocab New WordleApp.Vocabulary File to Use
     */
    public static void changeVocab(WordleApp app, InputStream newVocab) {
        if (newVocab != null) {
            app.setVocabFile(newVocab);
            app.setVocab(newVocab.toString());
            app.reset();
        } else {
            System.out.println("Error: New vocabulary file not found.");
        }
    }

    /**
     * Reloads the WordleApp.Vocabulary File
     * @param newVocabFile the new vocabulary file to use
     */
    public static void reloadVocabulary(WordleApp app, InputStream newVocabFile) {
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
            Set<String> exclusions = Files.lines(Paths.get("resources/exclusion.txt"))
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
