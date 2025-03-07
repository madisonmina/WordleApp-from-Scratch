import java.io.File;
import java.util.HashMap;

/**
 * @author vanget
 * @version 1.0
 * @created 13-Feb-2025 11:13:59 AM
 */
public class Database {

	private File vocabFile = new File("data/wordle-official-1.txt");
	private final HashMap<String, Integer> guessedWords;

	public Database() {
		guessedWords = new HashMap<>();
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