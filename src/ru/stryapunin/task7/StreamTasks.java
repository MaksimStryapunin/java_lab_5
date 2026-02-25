package ru.stryapunin.task7;

import java.util.*;
import java.util.stream.Collectors;

public class StreamTasks {

    public static Polyline buildPolyline(List<Point> points) {
        return new Polyline(
                points.stream()
                        .map(Point::normalized)
                        .distinct()
                        .sorted(Comparator.comparingInt(p -> p.x))
                        .collect(Collectors.toList())
        );
    }
}