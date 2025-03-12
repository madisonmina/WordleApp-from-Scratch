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

	public List<String> getTopThreeGuessedWords() {
		return guessedWords.entrySet()
				.stream()
				.sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
				.limit(3)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
	}

	public List<String> getBottomThreeGuessedWords() {
		return guessedWords.entrySet()
				.stream()
				.sorted(Map.Entry.comparingByValue())
				.limit(3)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
	}

	public List<Character> getTopThreeGuessedLetters() {
		return guessedLetters.entrySet()
				.stream()
				.sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
				.limit(3)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
	}
	public List<Character> getBottomThreeGuessedLetters() {
		return guessedLetters.entrySet()
				.stream()
				.sorted(Map.Entry.comparingByValue())
				.limit(3)
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());
	}

}
