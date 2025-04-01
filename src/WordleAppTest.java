/*
 * Course: SWE2710 - 121
 * Spring 2025
 * [title]
 * Name: Madison Mina
 * Created: 3/12/2025
 */

import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
//import org.junit.jupiter.api.Test;
//import org.testfx.api.FxRobot;
//import org.testfx.framework.junit5.ApplicationTest;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class WordleAppTest extends ApplicationTest {
//
//    private WordleApp wordleApp;
//
//    @Override
//    public void start(Stage stage) throws Exception {
//        wordleApp = new WordleApp();
//        wordleApp.start(stage);
//    }
//
//    @Test
//    public void testEnterWord() {
//        FxRobot robot = new FxRobot();
//
//        // Simulate typing a word
//        robot.clickOn("#firstOne").write("H");
//        robot.clickOn("#firstTwo").write("E");
//        robot.clickOn("#firstThree").write("L");
//        robot.clickOn("#firstFour").write("L");
//        robot.clickOn("#firstFive").write("O");
//
//        // Simulate pressing the Enter button
//        robot.clickOn("#enterButton");
//
//        // Verify the word was entered correctly
//        assertEquals("HELLO", wordleApp.getWord());
//    }
//
//
//    @Test
//    public void testUpdateLetterStats() {
//        String word = "hello";
//        userStats.updateLetterStats(word);
//
//        // Verify that the letter stats were updated correctly
//        assertEquals(1, database.getGuessedLetters().get('h'));
//        assertEquals(1, database.getGuessedLetters().get('e'));
//        assertEquals(2, database.getGuessedLetters().get('l'));
//        assertEquals(1, database.getGuessedLetters().get('o'));
//    }
//
//    @Test
//    public void testCalculateAverage() {
//        userStats.calculateAverage(3);
//        userStats.calculateAverage(5);
//
//        // Verify that the average was calculated correctly
//        assertEquals(4, userStats.getAverageGuesses());
//    }
//
//    @Test
//    public void testUpdateMostCommonWords() {
//        userStats.updateMostCommonWords();
//
//        // Verify that the most common words were updated correctly
//        assertNotNull(userStats.getMostWordsLabel().getText());
//    }
//
//    @Test
//    public void testUpdateMostCommonLetter() {
//        userStats.updateMostCommonLetter();
//
//        // Verify that the most common letter was updated correctly
//        assertNotNull(userStats.getMostLettersLabel().getText());
//    }
//}
