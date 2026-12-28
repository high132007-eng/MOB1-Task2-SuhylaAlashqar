package com.example.tipcalculator;

public class TipCalculator {
    public static double calculate(String billText, String percentText, boolean roundUp) {
        double bill = value(billText);
        double percent = value(percentText);
        double tip = bill * percent / 100.0;
        if (!Double.isFinite(tip)) {
            return 0.0;
        }
        return roundUp ? Math.ceil(tip) : tip;
    }

    private static double value(String input) {
        try {
            double number = Double.parseDouble(input.trim());
            return Double.isFinite(number) && number >= 0 ? number : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
