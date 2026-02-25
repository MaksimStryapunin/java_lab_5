package ru.stryapunin.task3;

import java.util.List;

public class ListTasks {
    public static <T> void removeAll(List<T> list, T value) {
        list.removeIf(v -> v.equals(value));
    }
}
