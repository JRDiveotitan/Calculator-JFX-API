package com.example.calculatorjfxapi;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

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

        StringBuilder number = new StringBuilder();//collects digits of current number
        boolean rootNext = false;// true when the next number should be square-rooted
        boolean negateNext = false;// true when there is a negative
        List<String> tokens = new ArrayList<>();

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

                tokens.add(String.valueOf(value));
                boolean isOperator = !Character.isDigit(ch) && ch != 'π' && ch != '%';
                if (isOperator) {
                    tokens.add(String.valueOf(ch));
                }
                number.setLength(0);//resets for the next number
            }
        }
        System.out.println(toPostFix(tokens));
        return evaluatePostFix(toPostFix(tokens)); //answer
    }

    private double evaluatePostFix(List<String> postFix) {
        Deque<Double> stack = new ArrayDeque<>();

        for (String token : postFix) {
            if (!isOperator(token)) {
                stack.push(Double.parseDouble(token));
                continue;
            }

            if (stack.size() < 2) {
                throw new IllegalArgumentException("Missing number");
            }

            double b = stack.pop(); //right side
            double a = stack.pop(); //left side
            stack.push(apply(a, token.charAt(0), b));
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }

    private List<String> toPostFix(List<String> tokens) {
        List<String> output = new ArrayList<>(); //the finished result
        Deque<String> stack = new ArrayDeque<>(); //operators waiting their turn

        for (String token : tokens) {
            if (!isOperator(token)) {
                output.add(token);
                continue;
            }

            while (!stack.isEmpty() && shouldPop(stack.peek(), token)) {
                output.add(stack.pop());
            }
            stack.push(token);
        }
        while (!stack.isEmpty()) {
            output.add(stack.pop());
        }

        return output;
    }

    private boolean shouldPop(String top, String current) {
        if (precedence(top) > precedence(current)) {
            return true;
        }
        if (precedence(top) == precedence(current) && !current.equals("^")) {
            return true;
        }
        return false;
    }

    private boolean isOperator(String token) {
        return token.length() == 1 && "+-*/^".contains(token);
    }

    private int precedence(String op) {
        return switch (op) {
            case "+", "-" -> 1;
            case "*", "/" -> 2;
            case "^" -> 3;
            default -> 0;
        };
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
