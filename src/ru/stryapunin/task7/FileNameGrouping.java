package ru.stryapunin.task7;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class FileNameGrouping {

    public static Map<Integer, List<String>> groupByNumber(String filename) throws IOException {
        return Files.lines(Paths.get(filename))
                .map(String::trim)                                  // убираем пробелы по краям
                .filter(line -> !line.isEmpty() && line.contains(":")) // отбрасываем пустые и без ":"
                .map(line -> line.split(":", 2))                    // делим на имя и номер
                .filter(parts -> parts.length == 2 && !parts[1].trim().isEmpty()) // проверяем, что номер есть
                .map(parts -> {
                    String name = parts[0].trim();
                    String numStr = parts[1].trim();

                    // Приводим имя к формату: первая заглавная, остальные строчные
                    if (!name.isEmpty()) {
                        name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
                    }

                    try {
                        int number = Integer.parseInt(numStr);
                        return new AbstractMap.SimpleEntry<>(number, name);
                    } catch (NumberFormatException e) {
                        return null; // если номер не число – пропускаем
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                ));
    }
}