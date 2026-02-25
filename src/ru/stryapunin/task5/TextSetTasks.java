package ru.stryapunin.task5;

import java.util.*;

public class TextSetTasks {

    private static final Set<Character> RUS_CONSONANTS = Set.of(
            'б','в','г','д','ж','з','к','л','м','н',
            'п','р','с','т','ф','х','ц','ч','ш','щ'
    );

    public static Set<Character> lettersInOneWord(
            List<String> words
    ) {
        Map<Character, Integer> counter = new HashMap<>();

        for (String word : words) {
            Set<Character> uniqueLetters = new HashSet<>();

            for (char c : word.toLowerCase().toCharArray()) {
                if (RUS_CONSONANTS.contains(c)) {
                    uniqueLetters.add(c);
                }
            }

            for (char c : uniqueLetters) {
                counter.put(c, counter.getOrDefault(c, 0) + 1);
            }
        }

        Set<Character> result = new TreeSet<>();
        counter.forEach((c, count) -> {
            if (count == 1) {
                result.add(c);
            }
        });

        return result;
    }
}