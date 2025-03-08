import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * @author vanget
 * @version 1.0
 * @created 13-Feb-2025 11:13:59 AM
 */
public class Database {

	private File vocabFile = new File("data/wordle-official-1.txt");
	private final HashMap<String, Integer> guessedWords;
	private final HashMap<Character, Integer> guessedLetters;


	public Database() {
		guessedWords = new HashMap<>();
		guessedLetters = new HashMap<>();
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

	public void setFile(File file){
		vocabFile = file;
	}

	public void addWord(String word) {
		if(guessedWords.containsKey(word)) {
			guessedWords.put(word, guessedWords.get(word) + 1);
		} else {
			guessedWords.put(word, 1);
		}
		addLetters(word);
		System.out.println(guessedWords);
	}

	public void addLetters(String word) {
		for(int i = 0; i < word.length(); i++) {
			char letter = word.charAt(i);
			if (guessedLetters.containsKey(letter)) {
				guessedLetters.put(letter, guessedLetters.get(letter) + 1);
			} else {
				guessedLetters.put(letter, 1);
			}
		}
		System.out.println(guessedLetters);
	}

	public String getMostCommonGuessedWords() {
		String mostCommonWord;
		if(guessedWords.isEmpty()) {
			mostCommonWord = "null";
		} else {
			mostCommonWord = guessedWords.keySet().iterator().next();
			for (String word : guessedWords.keySet()) {
				if (guessedWords.get(word) > guessedWords.get(mostCommonWord)) {
					mostCommonWord = word;
				}
			}
		}
		return mostCommonWord;
	}
	public char getMostCommonGuessedLetter() {
		char mostCommonLetter;
		if(guessedLetters.isEmpty()) {
			mostCommonLetter = '#';
		} else {
			mostCommonLetter = guessedLetters.keySet().iterator().next();
			for(char letter : guessedLetters.keySet()) {
				if(guessedLetters.get(letter) > guessedLetters.get(mostCommonLetter)) {
					mostCommonLetter = letter;
				}
			}
		}
		return mostCommonLetter;
	}
}