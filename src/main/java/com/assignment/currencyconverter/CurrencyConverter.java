package com.assignment.currencyconverter;

import java.util.Objects;

public class CurrencyConverter {
    public static double convert(double amount, String fromCurrency, String toCurrency) {
        Objects.requireNonNull(fromCurrency, "Исходная валюта не может быть null");
        Objects.requireNonNull(toCurrency, "Целевая валюта не может быть null");

        if (amount < 0) {
            throw new IllegalArgumentException("Сумма не может быть отрицательной");
        }

        double fromRate = ExchangeRateService.getRate(fromCurrency);
        double toRate = ExchangeRateService.getRate(toCurrency);

        if (fromRate == 0 || toRate == 0) {
            throw new IllegalArgumentException("Неизвестная валюта: " + fromCurrency + " или " + toCurrency);
        }

        return amount * (toRate / fromRate);
    }
}