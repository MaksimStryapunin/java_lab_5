package ru.stryapunin.validation;

import java.util.Scanner;

public final class InputValidator {

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputValidator() {
    }

    /* ---------- Целое число ---------- */
    public static int readInt(String message) {
        while (true) {
            System.out.print(message);

            if (!SCANNER.hasNextInt()) {
                System.out.println("Ошибка: введите целое число.");
                SCANNER.nextLine();
                continue;
            }

            int value = SCANNER.nextInt();
            SCANNER.nextLine();
            return value;
        }
    }

    /* ---------- Положительное целое ---------- */
    public static int readPositiveInt(String message) {
        while (true) {
            int value = readInt(message);
            if (value > 0) {
                return value;
            }
            System.out.println("Ошибка: число должно быть больше 0.");
        }
    }

    public static int readScorePart(String message) {
        while (true) {
            int value = readInt(message);

            if (value >= 0 && value <= 25) {
                return value;
            }

            System.out.println(
                    "Ошибка: значение должно быть от 0 до 25."
            );
        }
    }

    /* ---------- Строка ---------- */
    public static String readString(String message) {
        while (true) {
            System.out.print(message);
            String input = SCANNER.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Ошибка: строка не должна быть пустой.");
        }
    }

    public static String readNameWithLength(
            String message, int min, int max
    ) {
        while (true) {
            System.out.print(message);
            String input = SCANNER.nextLine().trim();

            if (!input.matches("[a-zA-Zа-яА-Я]+")) {
                System.out.println(
                        "Ошибка: допускаются только буквы."
                );
                continue;
            }

            if (input.length() < min || input.length() > max) {
                System.out.println(
                        "Ошибка: длина должна быть от "
                                + min + " до " + max + " символов."
                );
                continue;
            }

            return input;
        }
    }
}