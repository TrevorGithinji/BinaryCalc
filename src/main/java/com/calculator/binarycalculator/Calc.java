package com.calculator.binarycalculator;

public class Calc {
    private int num1;
    private int num2;

    public Calc(String bin1, String bin2) {
        this.num1 = Integer.parseInt(bin1, 2);
        this.num2 = Integer.parseInt(bin2, 2);
    }

    public String add() {
        return Integer.toBinaryString(num1 + num2);
    }

    public String subtract() {
        return Integer.toBinaryString(num1 - num2);
    }

    public String multiply() {
        return Integer.toBinaryString(num1 * num2);
    }

    public String divide() {
        if (num2 == 0) return "Error";
        return Integer.toBinaryString(num1 / num2);
    }
}