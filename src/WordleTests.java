import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.*;

import java.io.File;

public class WordleTests {

    private static WordleApp wordleApp;
    private static final File file = new File("data", "wordle-official-1.txt");

    @BeforeAll
    public static void initialize() {
        wordleApp = new WordleApp();
        wordleApp.generateListTestVer(file);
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
