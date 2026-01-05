import java.util.ArrayList;
import java.util.List;

public class Calculator {

    // Calculator implemented using TDD: tests first, then implementation
    private boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }


    public int calculate(String expression) {

        if (expression == null) {
            throw new IllegalArgumentException("Expression is null");
        }
        if (expression.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }

        // removing all whitespace (spaces, tabs, etc.)
        expression = expression.replaceAll("\\s+", "");

        //seperating the expression into numbers and operators:
        List<Integer> numbers = new ArrayList<>();
        List<Character> operators = new ArrayList<>();

        StringBuilder currentNumber = new StringBuilder();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (Character.isDigit(ch)) {
                // Building the current number (can be more than one digit)
                currentNumber.append(ch);
            } else if (isOperator(ch)) {
                // there must be a number before an operator
                if (currentNumber.length() == 0) {
                    throw new IllegalArgumentException("Invalid expression: operator is without number");
                }
                numbers.add(Integer.parseInt(currentNumber.toString()));
                currentNumber.setLength(0);
                operators.add(ch);
            } else {
                // Any other invalid character
                throw new IllegalArgumentException("Invalid character in expression: " + ch);
            }
        }
        // Adding the last number in the expression
        if (currentNumber.length() == 0) {
            throw new IllegalArgumentException("Expression cannot end with an operator");
        }
        numbers.add(Integer.parseInt(currentNumber.toString()));


        //Handling * and / first from left to right
        int index = 0;
        while (index < operators.size()) {
            char op = operators.get(index);
            if (op == '*' || op == '/') {
                int left = numbers.get(index);
                int right = numbers.get(index + 1);

                int partialResult;
                if (op == '*') {
                    partialResult = left * right;
                } else { // '/'
                    if (right == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    partialResult = left / right;
                }

                // Replace left and right with the result of the operation
                numbers.set(index, partialResult);
                numbers.remove(index + 1);
                operators.remove(index);

            } else {
                index++;
            }
        }

        //Now handling - and +  from left to right
        int result = numbers.get(0);
        for (int i = 0; i < operators.size(); i++) {
            char op = operators.get(i);
            int right = numbers.get(i + 1);

            if (op == '+') {
                result += right;
            } else if (op == '-') {
                result -= right;
            } else {
                throw new UnsupportedOperationException("Unknown operator: " + op);
            }
        }
        return result;
    }
}





