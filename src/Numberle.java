/*
 * Course: SWE2710 - 121
 * Spring 2025
 * Wordle Project
 * Name: Juan Otapa-Melgar
 * Created: 4/2/2025
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Numberle {

    private final File equationsFile;
    private List<String> equationOptions;
    private String referenceEquation;

    public Numberle() {
        equationsFile = new File("data", "math-official.txt");
        readData();
    }

    /**
     * Check if an equation contains an '=' sign
     * @param equation the equation to check
     * @return true if the equation contains an '=' sign, false otherwise
     */
    public boolean containsEqualSign(String equation) {
        boolean containsEquals = false;
        int counter = 0;
        while (!containsEquals && counter < equation.length()) {
            if (equation.charAt(counter) == '=') {
                containsEquals = true;
            } else {
                counter++;
            }
        }
        return containsEquals;
    }

    /**
     * Check whether two sides of an equation are equal to each other.
     * Calls an external helper method that calculates each side of the expression following PEMDAS rules
     * @param equation the equation to check if both sides are equal
     * @return true if both sides are equal, false if both sides are not equal
     */
    public boolean isEquationValid(String equation) {
        String[] parts = equation.split("=");
        if (parts.length != 2) {
            return false;
        }

        double left = 0 + parseExpression(parts[0].trim());
        double right = 0 + parseExpression(parts[1].trim());

        //check if they are equal
        //in case of weird division, have a very small margin of error
        return Math.abs(left - right) < 1e-9;
    }

    public String getReferenceEquation() {
        return referenceEquation;
    }

    /**
     * Get a reference equation for the game round
     */
    public void generateReferenceEquation() {
        Random random = new Random();
        int randomNumber = random.nextInt(equationOptions.size());
        referenceEquation = equationOptions.get(randomNumber);
    }

    /**
     * Read the equations in the equation file provided
     */
    private void readData() {
        equationOptions = new ArrayList<>();
        try (Scanner reader = new Scanner(equationsFile)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                if (!line.isEmpty()) {
                    equationOptions.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found");
        }
    }

    /**
     * Method that evaluates one side of the expression. Follows PEMDAS rules by doing any multiplication/division
     * first, from left to right, before doing any addition/subtraction, from left to right.
     * @param expression the mathematical expression to evaluate
     * @return the value of the expression.
     */
    private  double parseExpression(String expression) {
        List<Double> numbers = new ArrayList<>();
        List<Character> operations = new ArrayList<>();


        int i = 0;
        while (i < expression.length()) {
            // Handle negative numbers at the start or after operators
            boolean isNegative = false;
            if (expression.charAt(i) == '-') {
                if (i == 0 || "+-*/".indexOf(expression.charAt(i - 1)) != -1) {
                    isNegative = true;
                    i++;
                }
            }

            // Parse number
            int j = i;
            while (j < expression.length() && (Character.isDigit(expression.charAt(j))
                    || expression.charAt(j) == '.')) j++;
            double num = Double.parseDouble(expression.substring(i, j));
            if (isNegative) num = -num;
            i = j;

            // Do multiplication and division first, from left to right
            while (i < expression.length() && (expression.charAt(i) == '*' || expression.charAt(i) == '/')) {
                char op = expression.charAt(i++);
                boolean nextIsNegative = false;
                if (expression.charAt(i) == '-') {
                    nextIsNegative = true;
                    i++;
                }
                int k = i;
                while (k < expression.length() && (Character.isDigit(expression.charAt(k))
                        || expression.charAt(k) == '.')) k++;

                double next = Double.parseDouble(expression.substring(i, k));
                if (nextIsNegative) next = -next;

                num = (op == '*') ? num * next : num / next;
                i = k;
            }

            numbers.add(num);
            if (i < expression.length() && (expression.charAt(i) == '+' || expression.charAt(i) == '-')) {
                operations.add(expression.charAt(i++));
            }
        }

        // Do addition and subtraction, from left to right now
        double result = numbers.getFirst();
        for (int x = 0; x < operations.size(); x++) {
            if (operations.get(x) == '+') {
                result += numbers.get(x + 1);
            } else {
                result -= numbers.get(x + 1);
            }
        }

        return result;
    }
}
