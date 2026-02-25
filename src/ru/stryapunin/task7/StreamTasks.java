package ru.stryapunin.task7;

import java.util.*;
import java.util.stream.Collectors;

public class StreamTasks {

    public static Polyline buildPolyline(List<Point> points) {
        return new Polyline(
                points.stream()
                        .distinct()
                        .map(Point::normalized)
                        .sorted(Comparator.comparingInt(p -> p.x))
                        .collect(Collectors.toList())
        );
    }
}