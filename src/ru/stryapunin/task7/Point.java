package ru.stryapunin.task7;

public class Point {

    public final int x;
    public final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Point normalized() {
        return new Point(x, Math.abs(y));
    }

    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }
}