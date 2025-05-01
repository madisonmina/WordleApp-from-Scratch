/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdminViewControllerTests {
    private WordleApp wordleApp;
    private AdminViewController controller;

    @BeforeEach
    public void initialize(){
        wordleApp = new WordleApp();
        controller = new AdminViewController();
        AdminViewController.wordleApp = wordleApp;
    }
    @Test
    void testOpenWindows() {
        AdminViewController.openWindows();
        assertNotNull(AdminViewController.adminView, "AdminView should be initialized");
    }

    @Test
    void testClose() {
        AdminViewController.openWindows();
        controller.close();
        assertNull(AdminViewController.adminView, "AdminView should be null after closing");
    }

    @Test
    void testAdminSubmitButton() {
        // Simulate changing the vocab file
        String initialVocab = wordleApp.getVocab();
        controller.adminSubmitButton();
        String updatedVocab = wordleApp.getVocab();

        // Check if the vocab file was changed (assuming WordleApp updates it)
        assertNotEquals(initialVocab, updatedVocab);
    }
}

