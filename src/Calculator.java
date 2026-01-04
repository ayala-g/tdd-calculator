// Half implemented  —  will be implemented part after part while testing

public class Calculator {

    public int calculate(String expression) {
        //removing spaces:
        expression = expression.replace(" ","");

        //first we're gonna handle the addition option:
        if(expression.contains("+")){
            //separating the string into the numbers we need to sum by the sign +
            String[] parts = expression.split("\\+");
            int sum = 0;
            for (String part : parts){
                // converting the parts to Integers and summing it
                sum += Integer.parseInt(part);
            }
            return sum;
        }

        //then we're gonna handle the subtraction option:
        if (expression.contains("-")) {
            String[] parts = expression.split("\\-");
            int result = Integer.parseInt(parts[0]);
            for (int i=1; i<parts.length; i++){
                result -= Integer.parseInt(parts[i]);
            }
            return result;
        }

        //then we're gonna handle the multiplication option:
        if (expression.contains("*")){
            String [] parts =expression.split("\\*");
            int result = 1;
            for (String part :parts){
                result *= Integer.parseInt(part);
            }
            return result;
        }

        //then we're gonna handle the division option:
        if (expression.contains("/")){
            String[] parts = expression.split("/");
            int result = Integer.parseInt(parts[0]);
            for (int i=1; i<parts.length; i++){
                int value = Integer.parseInt(parts[i]);
                if(value==0){
                    throw new ArithmeticException("Division by zero");
                }
                result /=value;
            }
            return result;
        }

        // if there is an operation we didn't implement yet,
        // we want to know about it instead of getting a wrong result
        throw new UnsupportedOperationException("Operation not supported yet");
    }
}
