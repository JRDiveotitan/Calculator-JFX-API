package com.example.calculatorjfxapi;

public class Calculator {
    public double add(double a, double b) {
        return a + b;
    }

    public double sub(double a, double b) {
        return a - b;
    }

    public double mul(double a, double b) {
        return a * b;
    }

    public double div(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }

    public double power(double a, double b) {
        if (a == 0) {
            return 0;
        }
        if (b == 0) {
            return 1;
        }
        return Math.pow(a, b);
    }

    public double root(double a) {
        if (a == 0) {
            return 0;
        }
        return Math.sqrt(a);
    }

    public double percent(double a) {
        if (a == 0) {
            return 0;
        }
        return a / 100;
    }

    public double evaluate(String expression) {
        //corrects operators
        expression = expression.replace("×", "*").replace("÷", "/").replace("−", "-");

        double result = 0;//total result
        char op = '+';//initial operator
        StringBuilder number = new StringBuilder();//collects digits of current number
        boolean rootNext = false;// true when the next number should be square-rooted
        boolean negateNext = false;// true when there is a negative

        //for loop
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i); //current character
            //System.out.println("operator: " + ch + " code: " + (int) ch);

            if (Character.isDigit(ch)) {
                number.append(ch); //builds number if still building
            }

            if (ch == '√') {
                rootNext = true;
                continue; // skip the rest of this iteration
            }

            if (ch == '-' && number.length() == 0) {
                negateNext = !negateNext;
                continue;
            }

            if (ch == 'π') {
                if (number.length() > 0) {
                    throw new IllegalArgumentException("Need an operator before π");
                }
                number.append(Math.PI);
            }

            if (ch == '%') {
                if (number.length() == 0) {
                    throw new IllegalArgumentException("Need an operator before %");
                }
                double pct = percent(Double.parseDouble(number.toString()));
                number.setLength(0);
                number.append(pct);
            }

            //Hit an operator OR reached last character
            if ((!Character.isDigit(ch) && ch != 'π' && ch != '%') || i == expression.length() - 1) {
                double value = Double.parseDouble(number.toString());//converts digits to a number
                if (rootNext) {
                    value = root(value);
                    rootNext = false; // reset root
                }
                if (negateNext) {
                    value = -value;
                    negateNext = false; // reset negate
                }

                result = apply(result, op, value);//runs calculation to total
                op = ch;//remembers the operator
                number.setLength(0);//resets for the next number
            }
        }
        return result; //answer
    }

    public double apply(double a, char op, double b) {
        return switch (op) {
            case '+' -> add(a, b);
            case '-' -> sub(a, b);
            case '*' -> mul(a, b);
            case '/' -> div(a, b);
            case '^' -> power(a, b);
            default -> throw new IllegalArgumentException("Unknown operator");
        };
    }
}
