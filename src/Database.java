/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author vanget
 * @version 1.0
 */
public class Database {

    private File vocabFile = new File("resources/wordle-official-1.txt");
    private static final HashMap<String, Integer> guessedWords = new HashMap<>();
    private static final HashMap<Character, Integer> guessedLetters = new HashMap<>();
    public static History history;

	public static Database instance = new Database();
	private Database() { }

	public static Database getInstance() {
		return instance;
	}

    public static History getHistory() {
        if (history == null) {
            history = new History(StartScreenController.USERNAME);
        }
        return history;
    }

    public HashMap<String, Integer> getGuessedWords() {
        return guessedWords;
    }

    public HashMap<Character, Integer> getGuessedLetters() {
        return guessedLetters;
    }

    public File getFile() {
        return vocabFile;
    }

    public void setFile(File file) {
        vocabFile = file;
    }

    public void addWord(String word) {
        if (guessedWords.containsKey(word)) {
            guessedWords.put(word, guessedWords.get(word) + 1);
        } else {
            guessedWords.put(word, 1);
        }
        addLetters(word);
        history.addWord(word);
    }

    public void addLetters(String word) {
        for (int i = 0; i < word.length(); i++) {
            char letter = word.charAt(i);
            if (guessedLetters.containsKey(letter)) {
                guessedLetters.put(letter, guessedLetters.get(letter) + 1);
            } else {
                guessedLetters.put(letter, 1);
            }
            history.addLetter(letter);
        }
    }

    public void addGuesses(int guesses, int wins) {
        history.incrementGuesses(guesses, wins);
    }

    public List<String> getTopThreeGuessedWords() {
        return Arrays.stream(history.getMostCommonGuesses()).toList();
    }

    public List<String> getTopThreeGuessedWordsADMIN() {
        return Arrays.stream(history.getMostCommonGuessesAdmin()).toList();
    }

    public List<String> getBottomThreeGuessedWords() {
        return Arrays.stream(history.getLeastCommonGuesses()).toList();
    }

    public List<String> getBottomThreeGuessedWordsADMIN() {
        return Arrays.stream(history.getLeastCommonGuessesAdmin()).toList();
    }

    public List<Character> getTopThreeGuessedLetters() {
        return Arrays.stream(history.getMostCommonLetters()).toList();
    }

    public List<Character> getTopThreeGuessedLettersADMIN() {
        return Arrays.stream(history.getMostCommonLettersAdmin()).toList();
    }

    public List<Character> getBottomThreeGuessedLetters() {
        return Arrays.stream(history.getLeastCommonLetters()).toList();
    }

    public List<Character> getBottomThreeGuessedLettersADMIN() {
        return Arrays.stream(history.getLeastCommonLettersAdmin()).toList();
    }

    public static void resetMaps() {
        guessedWords.clear();
        guessedLetters.clear();
        getHistory().clearMaps();
    }

    /**
     * Finds and returns the top n elements within a given hashmap based on the value component
     *
     * @param map    the hashmap containing the key-value pairs
     * @param amount number of top elements to return from the hashmap
     * @param <K>    the parameter type associated with each key. In this context, what game data we're reading,
     *               'String' for word data, 'Character' for letter data.
     * @return a LinkedHashMap that contains the top n elements based on their value component,
     * the hashmap is linked from the highest value, to the lowest value.
     */
    public <K> LinkedHashMap<K, Integer> getTopNElements(Map<K, Integer> map, int amount) {
        return map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(amount)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, _) -> e1,
                        LinkedHashMap::new
                ));
    }

    /**
     * Finds and returns the bottom n elements within a given hashmap based on the value component
     *
     * @param map    the hashmap containing the key-value pairs
     * @param amount number of top elements to return from the hashmap
     * @param <K>    the parameter type associated with each key. In this context, what game data we're reading,
     *               'String' for word data, 'Character' for letter data.
     * @return a LinkedHashMap that contains the bottom n elements based on their value component,
     * the hashmap is linked from the lowest value, to the highest value.
     */
    public <K> LinkedHashMap<K, Integer> getBottomNElements(Map<K, Integer> map, int amount) {
        return map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(amount)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, _) -> e1,
                        LinkedHashMap::new
                ));
    }

}
