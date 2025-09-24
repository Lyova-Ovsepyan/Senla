package com.assignment.hangman;

import java.nio.charset.StandardCharsets;
import java.util.*;

public class HangmanGame {
    private static final int MAX_LIVES = 6;
    private static final String[] WORDS = {
            "алгоритм", "инкапсуляция", "компилятор", "интерфейс",
            "полиморфизм", "наследование", "структура", "библиотека",
            "переменная", "конструктор", "исключение", "поток",
            "массив", "рекурсия", "функция"
    };

    private final String word;
    private final Set<Character> guessed = new HashSet<>();
    private int lives = MAX_LIVES;

    public HangmanGame(String word) {
        this.word = word.toLowerCase(Locale.ROOT);
    }

    private String masked() {
        StringBuilder sb = new StringBuilder();
        for (char c : word.toCharArray()) {
            sb.append(guessed.contains(c) ? c : '_').append(' ');
        }
        return sb.toString().trim();
    }

    private boolean isWon() {
        for (char c : word.toCharArray()) {
            if (!guessed.contains(c)) return false;
        }
        return true;
    }

    private void printHangman() {
        String[] stages = new String[] {
            "  +---+\n  |   |\n      |\n      |\n      |\n      |\n========",
            "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n========",
            "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n========",
            "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n========",
            "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========"
        };
        int idx = Math.max(0, Math.min(stages.length - 1, MAX_LIVES - lives));
        System.out.println(stages[idx]);
    }

    public static void main(String[] args) {
        Random rnd = new Random();
        String chosen = WORDS[rnd.nextInt(WORDS.length)];
        HangmanGame game = new HangmanGame(chosen);
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

        System.out.println("=== Виселица ===");
        while (game.lives > 0 && !game.isWon()) {
            System.out.println();
            System.out.println("Слово: " + game.masked());
            System.out.println("Осталось жизней: " + game.lives);
            game.printHangman();
            System.out.print("Введите букву: ");
            String line = sc.nextLine().trim().toLowerCase(Locale.ROOT);
            if (line.isEmpty() || line.codePointCount(0, line.length()) != 1) {
                System.out.println("Введите ровно одну букву.");
                continue;
            }
            char ch = line.charAt(0);
            if (!Character.isLetter(ch)) {
                System.out.println("Допустимы только буквы.");
                continue;
            }
            if (game.guessed.contains(ch)) {
                System.out.println("Эта буква уже вводилась.");
                continue;
            }
            game.guessed.add(ch);
            if (game.word.indexOf(ch) >= 0) {
                System.out.println("Есть такая буква!");
            } else {
                game.lives--;
                System.out.println("Неверно — жизнь потеряна.");
            }
        }

        System.out.println();
        if (game.isWon()) {
            System.out.println("Поздравляем! Слово: " + game.word);
        } else {
            game.printHangman();
            System.out.println("Вы проиграли. Загаданное слово: " + game.word);
        }
    }
}
