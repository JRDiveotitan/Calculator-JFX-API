package com.example.calculatorjfxapi;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import com.example.calculatorjfxapi.Calculator;

import java.text.DecimalFormat;

public class CalcController {
    @FXML
    private TextField display;

    private boolean justEvaluated = false;
    private String lastResult = "";

    private final Calculator calculator = new Calculator();

    @FXML
    private void onDigitClick(ActionEvent e) {
        if (justEvaluated) {
            display.setText("");
            justEvaluated = false;
        }
        String digit = ((Button) e.getSource()).getText();
        display.appendText(digit);

    }

    @FXML
    private void onOperatorClick(ActionEvent e) {
        if (justEvaluated) {
            display.setText(lastResult);
            justEvaluated = false;
        }
        String operator = ((Button) e.getSource()).getText();
        display.appendText(operator);
    }

    @FXML
    private void onBackspaceClick() {
        String text = display.getText();
        if (!text.isEmpty()) {
            display.setText(text.substring(0, text.length() - 1));
        }
    }

    @FXML
    private void onClearClick() {
        display.setText("");
    }

    private static final DecimalFormat FMT = new DecimalFormat("0.##########");

    @FXML
    private void onEqualsClick() {
        String text = display.getText();
        if (text.isEmpty()) {
            return;
        }
        if (justEvaluated) {
            return;
        }
        try {
            double result = calculator.evaluate(text);

            if (Double.isNaN(result) || Double.isInfinite(result)) {
                throw new ArithmeticException("Undefined result");
            }

            String shown = FMT.format(result);
            display.setText(text + " = " + shown);
            lastResult = shown;
        } catch (ArithmeticException | IllegalArgumentException ex) {
            display.setText("Error");
            lastResult = "";
        }
        justEvaluated = true;
    }
}
