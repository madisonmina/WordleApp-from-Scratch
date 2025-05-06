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
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * @author vanget
 * @version 1.0
 */
public class History {
    private static String username;
    private File datafile;
    private double avgGuesses;
    private double avgGuessesADMIN;

    private HashMap<String, Integer> guessMap;
    private HashMap<Character, Integer> letterMap;

    private HashMap<String, Integer> guessMapADMIN;
    private HashMap<Character, Integer> letterMapADMIN;

    private String[] mostCommonGuesses;
    private String[] leastCommonGuesses;
    private Character[] mostCommonLetters;
    private Character[] leastCommonLetters;

    private int games;
    private int guesses;

    private int gamesADMIN;
    private int guessesADMIN;

    private String[] mostCommonGuessesADMIN;
    private String[] leastCommonGuessesADMIN;
    private Character[] mostCommonLettersADMIN;
    private Character[] leastCommonLettersADMIN;

    public History(String username) {
        this.username = username;
        datafile = new File(username + ".txt");
        guessMap = new HashMap<>();
        letterMap = new HashMap<>();

        guessMapADMIN = new HashMap<>();
        letterMapADMIN = new HashMap<>();
        getData();
    }

    public static String getUsername() {
        return username;
    }

    public void getData() {
        System.out.println(datafile.getPath());
        int counter = 0;
        try(Scanner reader = new Scanner(new FileInputStream(datafile))){
            while(reader.hasNext()){
                if(counter == 0){
                    String[] guessCalculation = reader.nextLine().split("/");
                    int guessed = Integer.parseInt(guessCalculation[0]);
                    int played = Integer.parseInt(guessCalculation[1]);
                    guesses = guessed;
                    games = played;
                    avgGuesses = (double) guessed / played;
                } else if(counter == 1){
                    String[] guessTracking = reader.nextLine().split(" ");
                    for (String stat : guessTracking) {
                        String[] data = stat.split("=");
                        if(data.length == 2) {
                            data[0] = data[0].replace("{", "");
                            data[1] = data[1].replace("}", "");
                            data[1] = data[1].replace(",", "");
                            guessMap.put(data[0], Integer.parseInt(data[1]));
                        }
                    }
                } else if(counter == 2){
                    String[] letterStats = reader.nextLine().split(" ");
                    for(String stat: letterStats){
                        String[] data = stat.split("=");
                        if(data.length == 2) {
                            data[0] = data[0].replace("{", "");
                            data[1] = data[1].replace("}", "");
                            data[1] = data[1].replace(",", "");
                            letterMap.put(data[0].charAt(0), Integer.parseInt(data[1]));
                        }
                    }
                } else {
                    showErrorAlert("Invalid File Format", "The format of the data file is incorrect.");
                }
                counter++;
            }
        }
        catch (Exception e){
            showErrorAlert("File Not Found", e.getStackTrace().toString());// "The data file could not be found or opened.");
        }

        // ADMIN
        int adminCounter = 0;
        InputStream adminStream = getClass().getResourceAsStream("admin.txt");
        try (Scanner reader = new Scanner(new InputStreamReader(adminStream))) {
            while (reader.hasNext()) {
                String line = reader.nextLine();

                if (adminCounter == 0) {
                    String[] guessCalculation = line.split("/");
                    int guessed = Integer.parseInt(guessCalculation[0].trim());
                    int played = Integer.parseInt(guessCalculation[1].trim());
                    guessesADMIN = guessed;
                    gamesADMIN = played;
                    avgGuessesADMIN = (double) guessed / played;
                } else if (adminCounter == 1) {
                    line = line.replaceAll("[{}]", "");
                    String[] guessTracking = line.split(", ");
                    for (String stat : guessTracking) {
                        String[] data = stat.split("=");
                        if (data.length == 2) {
                            guessMapADMIN.put(data[0].trim(), Integer.parseInt(data[1].trim()));
                        }
                    }
                } else if (adminCounter == 2) {
                    line = line.replaceAll("[{}]", "");
                    String[] letterStats = line.split(", ");
                    for (String stat : letterStats) {
                        String[] data = stat.split("=");
                        if (data.length == 2) {
                            letterMapADMIN.put(data[0].trim().charAt(0), Integer.parseInt(data[1].trim()));
                        }
                    }
                } else {
                    System.out.println("INVALID FILE FORMAT");
//                    showErrorAlert("Invalid Admin File Format", "The format of the admin data file is incorrect.");
                }
                adminCounter++;
            }
        }
        catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(e.toString()).append("\n");
            for (StackTraceElement element : e.getStackTrace()) {
                sb.append("    at ").append(element.toString()).append("\n");
            }
            showErrorAlert("Admin File Not Found", sb.toString());
        }
    }

    private void showErrorAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText("An error occurred");

        TextArea textArea = new TextArea(content);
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

    public void updateData() {
        try(FileWriter writer = new FileWriter(datafile)) {
            writer.write(guesses+"/"+games+"\n");
            writer.write(guessMap.toString() + "\n");
            writer.write(letterMap.toString() + "\n");
            System.out.println("successfully wrote to user");
        } catch (IOException e) {
            System.out.println("file not found");
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("An error occurred");
            alert.show();
        }

        try (FileWriter writer = new FileWriter("admin.txt")) {
            writer.write(guessesADMIN+"/"+gamesADMIN+"\n");
            writer.write(guessMapADMIN.toString() + "\n");
            writer.write(letterMapADMIN.toString() + "\n");
            System.out.println("successfully wrote to admin");
        } catch (IOException e) {
            System.out.println("file not found");
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Admin File Not Found");
            alert.setHeaderText("An error occurred");
            alert.show();
        }
    }

    public void addWord(String word) {
        if(guessMap.containsKey(word)) {
            guessMap.compute(word, (k, value) -> value + 1);
        } else {
            guessMap.put(word, 1);
        }

        if(guessMapADMIN.containsKey(word)){
            guessMapADMIN.compute(word, (k, value) -> value + 1);
        } else {
            guessMapADMIN.put(word, 1);
        }
    }

    public void addLetter(char letter) {
        if(letterMap.containsKey(letter)){
            letterMap.compute(letter, (k, value) -> value + 1);
        } else {
            letterMap.put(letter, 1);
        }

        if(letterMapADMIN.containsKey(letter)){
            letterMapADMIN.compute(letter, (k, value) -> value + 1);
        } else {
            letterMapADMIN.put(letter, 1);
        }
    }

    public void clearMaps() {
        guessMap.clear();
        letterMap.clear();
        guessMapADMIN.clear();
        letterMapADMIN.clear();
        guesses = 0;
        games = 0;
        guessesADMIN = 0;
        gamesADMIN = 0;
    }

    public double getAvgGuesses(){
        return avgGuesses;
    }

    public void incrementGuesses(int x, int y){
        guesses += x;
        games += y;

        guessesADMIN += x;
        gamesADMIN += y;
    }

    public String[] getMostCommonGuesses() {
        mostCommonGuesses = guessMap.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList().toArray(new String[3]);
        return mostCommonGuesses;
    }

    public String[] getMostCommonGuessesAdmin() {
        mostCommonGuessesADMIN = guessMapADMIN.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList().toArray(new String[3]);
        return mostCommonGuessesADMIN;
    }

    public String[] getLeastCommonGuesses() {
        leastCommonGuesses = guessMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList().toArray(new String[3]);
        return leastCommonGuesses;
    }

    public String[] getLeastCommonGuessesAdmin() {
        leastCommonGuessesADMIN = guessMapADMIN.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList().toArray(new String[3]);
        return leastCommonGuessesADMIN;
    }

    public Character[] getMostCommonLetters() {
        mostCommonLetters = letterMap.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList().toArray(new Character[3]);
        return mostCommonLetters;
    }

    public Character[] getMostCommonLettersAdmin() {
        mostCommonLettersADMIN = letterMapADMIN.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList().toArray(new Character[3]);
        return mostCommonLettersADMIN;
    }

    public Character[] getLeastCommonLetters() {
        leastCommonLetters = letterMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList().toArray(new Character[3]);
        return leastCommonLetters;
    }

    public Character[] getLeastCommonLettersAdmin() {
        leastCommonLettersADMIN = letterMapADMIN.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList().toArray(new Character[3]);
        return leastCommonLettersADMIN;
    }

    public void setAvgGuesses(int avgGuesses) {
        this.avgGuesses = avgGuesses;
    }

    private void updateDataFile() {
        datafile = new File(StartScreenController.USERNAME + ".txt");
    }
}