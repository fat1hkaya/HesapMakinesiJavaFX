package sample.hesapmakinesi;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private TextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;


    @FXML
    private void HandleNumber(ActionEvent event) {
        Button btn = (Button) event.getSource();
        String value = btn.getText();

        if (startNewNumber) {
            display.setText(value);
            startNewNumber = false;
        } else {
            display.setText(display.getText() + value);
        }
    }


    @FXML
    private void HandleOperator(ActionEvent event) {
        Button btn = (Button) event.getSource();
        operator = btn.getText();
        firstNumber = Double.parseDouble(display.getText());
        startNewNumber = true;
    }


    @FXML
    private void HandleEquals(ActionEvent event) {
        double secondNumber = Double.parseDouble(display.getText());
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "x":
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "÷":
            case "/":
                if (secondNumber == 0) {
                    display.setText("Hata");
                    startNewNumber = true;
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        if (result == (int) result) {
            display.setText(String.valueOf((int) result));
        } else {
            display.setText(String.valueOf(result));
        }

        startNewNumber = true;
    }

    @FXML
    private void HandleAc(ActionEvent event) {
        display.setText("0");
        firstNumber = 0;
        operator = "";
        startNewNumber = true;
    }

    @FXML
    private void HandleBack(ActionEvent event) {
        String text = display.getText();

        if (text.length() > 1) {
            display.setText(text.substring(0, text.length() - 1));
        } else {
            display.setText("0");
            startNewNumber = true;
        }
    }

    @FXML
    private void HandleDot(ActionEvent event) {
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }
}
