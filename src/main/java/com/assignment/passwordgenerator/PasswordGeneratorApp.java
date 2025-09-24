package com.assignment.passwordgenerator;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.*;

public class PasswordGeneratorApp {
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!@#$%&*()-_=+[]{}<>?";

    private static final SecureRandom RNG = new SecureRandom();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        System.out.print("Введите длину пароля (8-12): ");
        int len;
        try {
            len = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Некорректный ввод.");
            return;
        }
        if (len < 8 || len > 12) {
            System.out.println("Длина должна быть 8-12.");
            return;
        }
        System.out.println("Пароль: " + generate(len));
    }

    private static String generate(int length) {
        List<Character> chars = new ArrayList<>(length);
        chars.add(randFrom(UPPER));
        chars.add(randFrom(LOWER));
        chars.add(randFrom(DIGITS));
        chars.add(randFrom(SPECIAL));

        String pool = UPPER + LOWER + DIGITS + SPECIAL;
        for (int i = 4; i < length; i++) {
            chars.add(randFrom(pool));
        }

        Collections.shuffle(chars, RNG);
        StringBuilder sb = new StringBuilder(length);
        for (char c : chars) sb.append(c);
        return sb.toString();
    }

    private static char randFrom(String s) {
        return s.charAt(RNG.nextInt(s.length()));
    }
}
