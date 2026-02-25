package ru.stryapunin.task2;

public class MeowService {
    public static int makeAllMeow(Meowable... cats) {
        int count = 0;
        for (Meowable cat : cats) {
            cat.meow();
            count++;
        }
        return count;
    }
}
