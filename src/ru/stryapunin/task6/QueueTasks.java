package ru.stryapunin.task6;

import java.util.Queue;

public class QueueTasks {

    public static <T> boolean isEqualSegment(Queue<T> queue, int i, int j) {
        Object[] arr = queue.toArray();
        if (i < 0 || j >= arr.length || i >= j) {
            return false;
        }
        for (int k = i; k <= j; k++) {
            if (!arr[i].equals(arr[k])) {
                return false;
            }
        }
        return true;
    }
}