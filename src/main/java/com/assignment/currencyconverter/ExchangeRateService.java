package com.assignment.currencyconverter;

import java.util.*;

final class ExchangeRateService {
    static final Map<String, Double> USD_PER_UNIT = Map.of(
            "USD", 1.0,
            "EUR", 0.93,
            "GBP", 0.80,
            "JPY", 149.0,
            "CNY", 7.30
    );

    private ExchangeRateService() { }

    static boolean isSupported(String cur) {
        return USD_PER_UNIT.containsKey(cur);
    }

    static Set<String> supported() {
        return USD_PER_UNIT.keySet();
    }

    public static double getRate(String currency) {
        return USD_PER_UNIT.get(currency);
    }
}