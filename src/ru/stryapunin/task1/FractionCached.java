package ru.stryapunin.task1;

public class FractionCached implements Fraction {
    private int numerator;
    private int denominator;
    private Double cachedValue;

    public FractionCached(int numerator, int denominator) {
        setNumerator(numerator);
        setDenominator(denominator);
    }

    @Override
    public double getValue() {
        if (cachedValue == null) {
            cachedValue = (double) numerator / denominator;
        }
        return cachedValue;
    }

    @Override
    public void setNumerator(int numerator) {
        this.numerator = numerator;
        cachedValue = null;
    }

    @Override
    public void setDenominator(int denominator) {
        if (denominator <= 0) {
            throw new IllegalArgumentException("Знаменатель должен быть > 0");
        }
        this.denominator = denominator;
        cachedValue = null;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
