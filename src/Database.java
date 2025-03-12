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

	/**
	 * Finds and returns the top n elements within a given hashmap based on the value component
	 * @param map the hashmap containing the key-value pairs
	 * @param amount number of top elements to return from the hashmap
	 * @param <K> the parameter type associated with each key. In this context, what game data we're reading,
	 * 'String' for word data, 'Character' for letter data.
	 * @return a LinkedHashMap that contains the top n elements based on their value component,
	 * the hashmap is linked from highest value, to lowest value.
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
	 * @param map the hashmap containing the key-value pairs
	 * @param amount number of top elements to return from the hashmap
	 * @param <K> the parameter type associated with each key. In this context, what game data we're reading,
	 * 'String' for word data, 'Character' for letter data.
	 * @return a LinkedHashMap that contains the bottom n elements based on their value component,
	 * the hashmap is linked from lowest value, to highest value.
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
