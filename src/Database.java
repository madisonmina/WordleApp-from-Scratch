import java.io.File;
import java.util.HashMap;

/**
 * @author vanget
 * @version 1.0
 * @created 13-Feb-2025 11:13:59 AM
 */
public class Database {
	private final char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();
	private File vocabFile = new File("data/wordle-official-1.txt");
	private final HashMap<String, Integer> guessedWords;
	private HashMap<Character, Integer> guessedLetters;

	public Database() {
		guessedWords = new HashMap<>();
		guessedLetters = new HashMap<>();
		initializeEmptyLetterTracking();
	}

	public File getFile() {
		return vocabFile;
	}

	public void setFile(File file){
		vocabFile = file;
	}

	public void addWord(String word) {
		if(guessedWords.containsKey(word)) {
			guessedWords.put(word, guessedWords.get(word) + 1);
		} else {
			guessedWords.put(word, 1);
		}
		System.out.println(guessedWords.entrySet());
	}

	public void updateLetters(String word) {
		for (int i = 0; i < word.length(); i++) {
			guessedLetters.replace(word.charAt(i), guessedLetters.get(word.charAt(i)) + 1);
		}
		//Checking if update was successful
		System.out.println(guessedLetters.entrySet());
	}

	/**
	 * Create and return an empty HashMap with letter usage details being at zero. Ideal
	 * for creating a new user or resetting data from a pre-existing user.
	 */
	private void initializeEmptyLetterTracking() {
		for (char letter : alphabet) {
			guessedLetters.put(Character.toUpperCase(letter), 0);
		}
	}


	public String getMostCommonGuessedWords() {
		if(guessedWords.isEmpty()) {
			return "No guesses have been recorded";
		}
		String mostCommonWord = guessedWords.keySet().iterator().next();
		for(String word : guessedWords.keySet()) {
			if(guessedWords.get(word) > guessedWords.get(mostCommonWord)) {
				mostCommonWord = word;
			}
		}
		return mostCommonWord;
	}
}