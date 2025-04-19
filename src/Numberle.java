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
        generateReferenceEquation();
    }

    public boolean equationExists(String equation) {
        if(equation.length() == referenceEquation.length()) {
            return equationOptions.contains(equation);
        }
        return false;
    }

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
        if (parts.length != 2) return false;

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
        System.out.println(referenceEquation);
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
     * @param expr the mathematical expression to evaluate
     * @return the value of the expression.
     */
    private static double parseExpression(String expr) {
        java.util.List<Double> numbers = new java.util.ArrayList<>();
        java.util.List<Character> ops = new java.util.ArrayList<>();

        // Multiplication and division first, from left to right
        int i = 0;
        while (i < expr.length()) {
            int j = i;
            while (j < expr.length() && (Character.isDigit(expr.charAt(j)) || expr.charAt(j) == '.')) j++;
            double num = Double.parseDouble(expr.substring(i, j));
            i = j;

            if (i < expr.length() && (expr.charAt(i) == '*' || expr.charAt(i) == '/')) {
                char op = expr.charAt(i++);
                int k = i;
                while (k < expr.length() && (Character.isDigit(expr.charAt(k)) || expr.charAt(k) == '.')) k++;
                double next = Double.parseDouble(expr.substring(i, k));
                num = (op == '*') ? num * next : num / next;
                i = k;
            }

            numbers.add(num);
            if (i < expr.length() && (expr.charAt(i) == '+' || expr.charAt(i) == '-')) {
                ops.add(expr.charAt(i++));
            }
        }

        //Addition and subtraction next, from left to right.
        double result = numbers.getFirst();
        for (int x = 0; x < ops.size(); x++) {
            if (ops.get(x) == '+') {
                result += numbers.get(x + 1);
            } else {
                result -= numbers.get(x + 1);
            }
        }
        return result;
    }
}
