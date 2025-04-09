import org.junit.jupiter.api.*;

import java.io.File;
import java.util.LinkedHashMap;

public class WordleTests {

    private static WordleApp wordleApp;
    private static final File file = new File("data", "wordle-official-1.txt");

    @BeforeEach
    public void initialize() {
        wordleApp = new WordleApp();
        wordleApp.generateListTestVer(file);
    }

    @Test
    public void databaseClassTests() {
        Database database = new Database();
        LinkedHashMap<String, Integer> leastUsedWordsTest = new LinkedHashMap<>();
        LinkedHashMap<Character, Integer>leastUsedLettersTest = new LinkedHashMap<>();

        //Test that the database class has no words
        Assertions.assertEquals(leastUsedWordsTest, database.getTopNElements(database.getGuessedWords(), 0));
        Assertions.assertEquals(leastUsedLettersTest, database.getTopNElements(database.getGuessedLetters(), 0));

        //Test getTopNElements method functionality
        //Add one word, but do not demonstrate any of the top elements
        database.addWord("hello");
        Assertions.assertEquals(leastUsedWordsTest, database.getTopNElements(database.getGuessedWords(), 0));
        Assertions.assertEquals(leastUsedLettersTest, database.getTopNElements(database.getGuessedLetters(), 0));
        //Test getBottomNElements method functionality
        //Has one word, but do not demonstrate it
        Assertions.assertEquals(leastUsedWordsTest,
                database.getBottomNElements(database.getGuessedWords(), 0));
        Assertions.assertEquals(leastUsedLettersTest,
                database.getBottomNElements(database.getGuessedLetters(), 0));

        leastUsedWordsTest.put("hello", 1);
        leastUsedLettersTest.put('h', 1);
        leastUsedLettersTest.put('e', 1);
        leastUsedLettersTest.put('l', 2);
        leastUsedLettersTest.put('o', 1);

        //Demonstrate the only word in the database "Hello" and its letters
        Assertions.assertEquals(leastUsedWordsTest,
                database.getTopNElements(database.getGuessedWords(), 1));
        Assertions.assertEquals(leastUsedLettersTest,
                database.getTopNElements(database.getGuessedLetters(), 4));


        LinkedHashMap<String, Integer> mostUsedWordsTest = new LinkedHashMap<>();
        LinkedHashMap<Character, Integer> mostUsedLettersTest = new LinkedHashMap<>();
        mostUsedWordsTest.put("admin", 99);
        mostUsedLettersTest.put('a', 99);
        mostUsedLettersTest.put('d', 99);
        mostUsedLettersTest.put('m', 99);
        mostUsedLettersTest.put('i', 99);
        mostUsedLettersTest.put('n', 99);
        for (int i = 0; i < 99; i++) {
            database.addWord("admin");
        }

        //Find the top most used word "admin" and its letters
        Assertions.assertEquals(mostUsedWordsTest, database.getTopNElements(database.getGuessedWords(), 1));
        Assertions.assertEquals(mostUsedLettersTest, database.getTopNElements(database.getGuessedLetters(), 5));

        //Find the least used word "hello" and its letters
        Assertions.assertEquals(leastUsedWordsTest,
                database.getBottomNElements(database.getGuessedWords(), 1));
        Assertions.assertEquals(leastUsedLettersTest,
                database.getBottomNElements(database.getGuessedLetters(), 4));

        LinkedHashMap<String, Integer> allUsedWordsTest = new LinkedHashMap<>();
        allUsedWordsTest.putAll(leastUsedWordsTest);
        allUsedWordsTest.putAll(mostUsedWordsTest);
        LinkedHashMap<Character, Integer> allUsedLettersTest = new LinkedHashMap<>();
        allUsedLettersTest.putAll(leastUsedLettersTest);
        allUsedLettersTest.putAll(mostUsedLettersTest);

        //Display all elements from previous tests
        //Should be "{hello=1, admin=99}" and "{h=1, e=1, l=2, o=1, a=99, d=99, m=99, i=99, n=99}"
        Assertions.assertEquals(allUsedWordsTest, database.getTopNElements(database.getGuessedWords(), 2));
        Assertions.assertEquals(allUsedLettersTest, database.getTopNElements(database.getGuessedLetters(), 9));
    }


    @Test
    public void enterGuessesTest() {
        //Start with zero guesses, make sure not null
        Assertions.assertEquals(0, wordleApp.getGuessCounterTestVer());

        //Enter two successful guesses
        wordleApp.enterWordTestVer("ADMIN");
        wordleApp.enterWordTestVer("HELLO");
        Assertions.assertEquals(2, wordleApp.getGuessCounterTestVer());

        //Enter unsuccessful guess, counter should be the same
        wordleApp.enterWordTestVer("AEIOU");
        Assertions.assertEquals(2, wordleApp.getGuessCounterTestVer());

        //Max out guess counter
        wordleApp.enterWordTestVer("ADMIN");
        wordleApp.enterWordTestVer("HELLO");
        wordleApp.enterWordTestVer("FLAME");
        wordleApp.enterWordTestVer("HELLO");
        Assertions.assertEquals(6, wordleApp.getGuessCounterTestVer());

        //Cannot enter anymore guesses
        wordleApp.enterWordTestVer("ADMIN");
        Assertions.assertEquals(6, wordleApp.getGuessCounterTestVer());
    }
}
