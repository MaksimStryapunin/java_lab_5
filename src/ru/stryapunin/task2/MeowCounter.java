package ru.stryapunin.task2;

public class MeowCounter implements Meowable {

    private final Meowable wrapped;
    private static int count = 0;

    public MeowCounter(Meowable wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void meow() {
        wrapped.meow();
        count++;
    }

    public static int getCount() {
        return count;
    }

    public static void reset() {
        count = 0;
    }
}