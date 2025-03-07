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
		System.out.println(guessedWords.toString());
	}

	public HashMap<String, Integer> getMostCommonGuessedWords() {
		return guessedWords;
	}
}