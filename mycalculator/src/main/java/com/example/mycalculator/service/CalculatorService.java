
package com.example.mycalculator.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public double calculate(double num1, double num2, String operation) {

        if (operation.equals("add")) {
            return num1 + num2;
        }

        else if (operation.equals("subtract")) {
            return num1 - num2;
        }

        else if (operation.equals("multiply")) {
            return num1 * num2;
        }

        else if (operation.equals("divide")) {
            if (num2 == 0) {
                throw new IllegalArgumentException("Cannot divide by zero");
            }
            return num1 / num2;
        }

        return 0;
    }

}
