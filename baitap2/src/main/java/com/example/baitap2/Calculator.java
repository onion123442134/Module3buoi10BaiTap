package com.example.baitap2;

public class Calculator {
    public static double calculate(double firstOperand, double secondOperand, String operator) throws Exception {
        switch (operator) {
            case "add":
                return firstOperand + secondOperand;
            case "sub":
                return firstOperand - secondOperand;
            case "mul":
                return firstOperand * secondOperand;
            case "div":
                if (secondOperand == 0) {
                    throw new Exception("Không thể chia cho 0!");
                }
                return firstOperand / secondOperand;
            default:
                throw new Exception("Toán tử không hợp lệ!");
        }
    }
}

