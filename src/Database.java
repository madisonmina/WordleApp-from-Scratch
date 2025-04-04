import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author vanget
 * @version 1.0
 * @created 13-Feb-2025 11:13:59 AM
 */
public class Database {

	private File vocabFile = new File("data/wordle-official-1.txt");
	private final HashMap<String, Integer> guessedWords = new HashMap<>();
	private final HashMap<Character, Integer> guessedLetters = new HashMap<>();
	public static History history = new History(StartScreenController.USERNAME);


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
		history.addWord(word);
	}

	public void addLetters(String word) {
		for(int i = 0; i < word.length(); i++) {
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
}