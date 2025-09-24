package com.assignment.currencyconverter;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class CurrencyConverterApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        System.out.println("=== Конвертер валют ===");
        System.out.print("Введите сумму: ");
        double amount;
        try {
            amount = Double.parseDouble(sc.nextLine().trim());
            if (amount < 0) throw new NumberFormatException();
        } catch (Exception e) {
            System.out.println("Некорректная сумма.");
            return;
        }

        System.out.print("Введите валюту (USD, EUR, GBP, JPY, CNY): ");
        String from = sc.nextLine().trim().toUpperCase(Locale.ROOT);
        if (!ExchangeRateService.isSupported(from)) {
            System.out.println("Валюта не поддерживается.");
            return;
        }

        System.out.printf("Сумма: %.2f %s%n", amount, from);
        System.out.println("------------------------------------------------");
        for (String target : ExchangeRateService.supported()) {
            double converted = CurrencyConverter.convert(amount, from, target);
            System.out.printf("%3s : %.2f%n", target, converted);
        }
    }
}
