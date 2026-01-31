package com.calculator.binarycalculator;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;

public class CalcController {

    @FXML
    private TextField displayField;

    private String currentInput = "";
    private String firstOperand = "";
    private char operator = ' ';

    @FXML
    private void onButtonClick(ActionEvent event) {
        String text = ((Button) event.getSource()).getText();

        switch (text) {
            case "C" -> reset();
            case "DEL" -> {
                if (!currentInput.isEmpty()) {
                    currentInput = currentInput.substring(0, currentInput.length() - 1);
                }
                updateDisplay(currentInput.isEmpty() ? "0" : currentInput);
            }
            case "+", "-", "*", "/" -> {
                if (!currentInput.isEmpty()) {
                    firstOperand = currentInput;
                    operator = text.charAt(0);
                    currentInput = "";
                    updateDisplay(String.valueOf(operator));
                }
            }
            case "=" -> {
                if (!firstOperand.isEmpty() && !currentInput.isEmpty() && operator != ' ') {
                    Calc calc = new Calc(firstOperand, currentInput);
                    String result = perform(calc, operator);
                    updateDisplay(result);
                    currentInput = result;
                    firstOperand = "";
                    operator = ' ';
                }
            }
            default -> { // Digits 0 or 1
                currentInput += text;
                updateDisplay(currentInput);
            }
        }
    }

    private void reset() {
        currentInput = "";
        firstOperand = "";
        operator = ' ';
        updateDisplay("0");
    }

    private void updateDisplay(String text) {
        displayField.setText(text);
    }

    private String perform(Calc calc, char operator) {
        return switch (operator) {
            case '+' -> calc.add();
            case '-' -> calc.subtract();
            case '*' -> calc.multiply();
            case '/' -> calc.divide();
            default -> "Error";
        };
    }
}
