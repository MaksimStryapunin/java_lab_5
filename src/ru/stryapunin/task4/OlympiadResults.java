package ru.stryapunin.task4;

import java.util.*;

public class OlympiadResults {

    public static void printWinners(Map<String, Integer> results) {
        int max = Collections.max(results.values());
        results.forEach((name, score) -> {
            if (score == max) {
                System.out.println(name);
            }
        });
    }
}