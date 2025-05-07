/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Group 5
 * Created: 2/5/2025
 */

import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;

import java.io.*;
import java.util.*;

public class PythonInvoker {
    private static WordleApp wordleApp;

    public static void setWordleApp(WordleApp app) {
        wordleApp = app;
    }

    public static void sendResults(Map<String, Object> results) {
        try {
//            boolean successful = (boolean) results.get("success");
            int guesses = (int) results.get("attempts");
            List<String> guessOrder = (List<String>) results.get("guesses");

            if (wordleApp != null) {
                for(int i = 0; i < guesses && i < guessOrder.size(); i++) {
                    String word = guessOrder.get(i).toUpperCase();
                    wordleApp.fillWord(word);

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    wordleApp.handleEnterButtonClick();
                }
            } else {
                System.out.println("ERROR: Cannot fill word because wordleApp is null");
            }
        } catch (Exception e) {
            System.out.println("Exception in sendResults: " + e.getMessage());
            StringBuilder sb = new StringBuilder();
            sb.append(e).append("\n");
            for (StackTraceElement element : e.getStackTrace()) {
                sb.append("    at ").append(element.toString()).append("\n");
            }
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("An error occurred");

            TextArea textArea = new TextArea(sb.toString());
            textArea.setEditable(false);
            textArea.setWrapText(true);
            textArea.setMaxWidth(Double.MAX_VALUE);
            textArea.setMaxHeight(Double.MAX_VALUE);

            GridPane.setVgrow(textArea, Priority.ALWAYS);
            GridPane.setHgrow(textArea, Priority.ALWAYS);

            GridPane contentPane = new GridPane();
            contentPane.setMaxWidth(Double.MAX_VALUE);
            contentPane.add(textArea, 0, 0);

            alert.getDialogPane().setContent(contentPane);
            alert.showAndWait();
        }
    }

    public static String convertListToString(List<String> list) {
        return String.join(",", list);
    }

    /**
     * Solve Wordle with a target word
     */
    public static Map<String, Object> solveWithTarget(String targetWord, List<String> wordListPath) throws Exception {
        List<String> command = new ArrayList<>();
        String wordListStr = convertListToString(wordListPath);
        System.out.println("wordListStr: " + wordListStr);
        command.add("python");
        command.add("src/main.py");
        command.add("--target");
        command.add(targetWord);
        command.add("--wordlist");
        command.add(wordListStr);

        return runPythonScript(command);
    }

    /**
     * Solve Wordle with a word list file.
     */
    public static Map<String, Object> solveWithWordList(String wordListPath) throws Exception {
        List<String> command = new ArrayList<>();
        command.add("python");
        command.add("src/main.py");
        command.add("--wordlist");
        command.add(wordListPath); // Path to the word list file

        return runPythonScript(command);
    }

    /**
     * Solve Wordle with predefined feedbacks
     */
    public static Map<String, Object> solveWithFeedbacks(List<String> feedbacks) throws Exception {
        List<String> command = new ArrayList<>();
        command.add("python");
        command.add("src/main.py");
        command.add("--feedbacks");
        command.addAll(feedbacks);

        return runPythonScript(command);
    }

    /**
     * Run Wordle solver in interactive mode
     */
    public static Map<String, Object> solveInteractive() throws Exception {
        List<String> command = new ArrayList<>();
        command.add("python");
        command.add("src/main.py");
        command.add("--interactive");

        return runPythonScript(command);
    }

    /**
     * Run the Python script with the specified command and parameters
     */
    private static Map<String, Object> runPythonScript(List<String> command) throws Exception {
        ProcessBuilder processBuilder = new ProcessBuilder(command);
        processBuilder.redirectErrorStream(true);
        Process process = processBuilder.start();

        // Use single output thread to collect results
        Map<String, Object> result = new HashMap<>();
        Thread outputThread = new Thread(() -> {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);

                    // Parse result line if present
                    if (line.startsWith("RESULT: ")) {
                        String resultStr = line.substring(8);
                        // Simple parsing of the result string
                        boolean success = resultStr.contains("'success': True");
                        int attempts = 0;
                        if (resultStr.contains("'attempts': ")) {
                            String attemptsStr = resultStr.split("'attempts': ")[1];
                            attemptsStr = attemptsStr.split(",")[0];
                            attempts = Integer.parseInt(attemptsStr);
                        }

                        // Extract guesses
                        List<String> guesses = new ArrayList<>();
                        if (resultStr.contains("'guesses': [")) {
                            String guessesStr = resultStr.split("'guesses': \\[")[1];
                            guessesStr = guessesStr.split("\\]")[0];
                            String[] guessesParts = guessesStr.split(", ");
                            for (String part : guessesParts) {
                                guesses.add(part.replace("'", ""));
                            }
                        }

                        result.put("success", success);
                        result.put("attempts", attempts);
                        result.put("guesses", guesses);
                    }
                }
            } catch (IOException e) {
                if (!Thread.currentThread().isInterrupted()) {
                    e.printStackTrace();
                }
            }
        });
        outputThread.start();

        // If interactive mode, we'll need a thread to handle user input
        if (command.contains("--interactive")) {
            Thread inputThread = startInputThread(process.getOutputStream());
            inputThread.join();
        }

        // Wait for process to complete
        int exitCode = process.waitFor();
        System.out.println("Python process exited with code: " + exitCode);

        // Clean up threads
        outputThread.join();

        return result;
    }

    private static Thread startInputThread(OutputStream outputStream) {
        Thread thread = new Thread(() -> {
            try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream));
                 Scanner scanner = new Scanner(System.in)) {

                while (!Thread.currentThread().isInterrupted() && scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    writer.write(input);
                    writer.newLine();
                    writer.flush();
                }
            } catch (IOException e) {
                if (!Thread.currentThread().isInterrupted()) {
                    e.printStackTrace();
                }
            }
        });
        thread.start();
        return thread;
    }

    public static void main(String[] args) throws Exception {
        // Example usage:

        String targetWord = args[0].toLowerCase();
        // 1. Solve with target word

        Map<String, Object> result1 = solveWithTarget(targetWord, wordleApp.getWordList());
        System.out.println("Target word result: " + result1);

        if (result1 != null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("An error occurred");

            TextArea textArea = new TextArea(result1.toString());
            textArea.setEditable(false);
            textArea.setWrapText(true);
            textArea.setMaxWidth(Double.MAX_VALUE);
            textArea.setMaxHeight(Double.MAX_VALUE);

            GridPane.setVgrow(textArea, Priority.ALWAYS);
            GridPane.setHgrow(textArea, Priority.ALWAYS);

            GridPane contentPane = new GridPane();
            contentPane.setMaxWidth(Double.MAX_VALUE);
            contentPane.add(textArea, 0, 0);

            alert.getDialogPane().setContent(contentPane);
            alert.showAndWait();
        }
        sendResults(result1);
    }
}