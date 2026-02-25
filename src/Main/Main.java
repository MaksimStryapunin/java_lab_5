package Main;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

import ru.stryapunin.task2.MeowCounter;
import ru.stryapunin.task2.Meowable;
import ru.stryapunin.task2.MeowService;
import ru.stryapunin.task7.FileNameGrouping;
import ru.stryapunin.validation.InputValidator;
import ru.stryapunin.task1.FractionCached;
import ru.stryapunin.task2.Cat;
import ru.stryapunin.task3.ListTasks;
import ru.stryapunin.task4.OlympiadResults;
import ru.stryapunin.task5.TextSetTasks;
import ru.stryapunin.task6.QueueTasks;
import ru.stryapunin.task7.Point;
import ru.stryapunin.task7.Polyline;
import ru.stryapunin.task7.StreamTasks;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.println("Выберите задание(1/2/3/4/5/6/7)");
        System.out.print(": ");
        int choose_task = InputValidator.readInt("Выберите пункт: ");
        switch (choose_task) {
            case 1: {
                task1();
                System.out.println("-----------------------------------------------------------------------------------------");
                break;
            }
            case 2: {
                System.out.println("-----------------------------------------------------------------------------------------");
                task2();
                System.out.println("-----------------------------------------------------------------------------------------");
                break;
            }
            case 3: {
                System.out.println("-----------------------------------------------------------------------------------------");
                task3();
                System.out.println("-----------------------------------------------------------------------------------------");
                break;
            }
            case 4: {
                System.out.println("-----------------------------------------------------------------------------------------");
                task4();
                System.out.println("-----------------------------------------------------------------------------------------");
                break;
            }
            case 5: {
                System.out.println("-----------------------------------------------------------------------------------------");
                task5();
                System.out.println("-----------------------------------------------------------------------------------------");
                break;
            }
            case 6: {
                System.out.println("-----------------------------------------------------------------------------------------");
                task6();
                System.out.println("-----------------------------------------------------------------------------------------");
                break;
            }
            case 7: {
                System.out.println("-----------------------------------------------------------------------------------------");
                System.out.println("Выберите задание(1/2)");
                System.out.print(": ");
                int switch_choose = scanner.nextInt();
                switch (switch_choose) {
                    case 1: {
                        task7_1();
                        System.out.println("-----------------------------------------------------------------------------------------");
                        break;
                    }
                    case 2: {
                        task7_2();
                        System.out.println("-----------------------------------------------------------------------------------------");
                        break;
                    }
                }
                break;
            }
        }
    }
    private static void task1() { //Задание 1
        int a = InputValidator.readInt("Введите числитель: ");
        int b = InputValidator.readPositiveInt("Введите знаменатель: ");

        FractionCached fraction = new FractionCached(a, b);
        System.out.println("Дробь: " + fraction);
        System.out.println("Значение: " + fraction.getValue());
    }
    private static void task2() { //Задание 2
        MeowCounter.reset();
        Meowable cat1 = new MeowCounter(new Cat("Барсик"));
        Meowable cat2 = new MeowCounter(new Cat("Мурзик"));
        int MewCount = MeowService.makeAllMeow(cat1, cat2, cat1, cat2);
        System.out.println("Количество мяуканий: " + MeowCounter.getCount());
    }
    private static void task3() { //Задание 3
        int size = InputValidator.readPositiveInt("Введите количество элементов списка: ");
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            int value = InputValidator.readInt("Элемент [ " + i + "]: ");
            list.add(value);
        }
        System.out.println("Исходный список: " + list);

        int removeValue = InputValidator.readInt("Введите значение для удаления: ");
        ListTasks.removeAll(list, removeValue);

        System.out.println("Результат: " + list);
    }

    private static void task4() { //Задание 4
        int count = InputValidator.readPositiveInt("Введите количество участников: ");
        Map<String, Integer> results = new HashMap<>();
        for (int i = 0; i < count; i++) {
            System.out.println("\nУчастник " + (i + 1));
            String lastName = InputValidator.readNameWithLength(
                    "Фамилия: ", 2, 20
            );
            String firstName = InputValidator.readNameWithLength(
                    "Имя: ", 2, 20
            );
            int s1 = InputValidator.readScorePart(
                    "Результат 1 (0–25): "
            );
            int s2 = InputValidator.readScorePart(
                    "Результат 2 (0–25): "
            );
            int s3 = InputValidator.readScorePart(
                    "Результат 3 (0–25): "
            );
            int total = s1 + s2 + s3;
            results.put(
                    lastName + " " + firstName,
                    total
            );
        }
        System.out.println("\nВсе результаты:");
        results.forEach(
                (name, score) ->
                        System.out.println(name + " — " + score)
        );

        System.out.println("\nПобедители:");
        OlympiadResults.printWinners(results);
    }

    private static void task5() { //Задание 5
        String filename = InputValidator.readString("Введите имя файла: ");
        List<String> words = new ArrayList<>();
        try (Scanner fileScanner = new Scanner(new File(filename))) {
            while (fileScanner.hasNext()) {
                String word = fileScanner.next().replaceAll("[^а-яА-ЯёЁ]", "").toLowerCase();
                if (!word.isEmpty()) {
                    words.add(word);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден.");
            return;
        }
        System.out.println("Слова: " + words);
        Set<Character> result = TextSetTasks.lettersInOneWord(words);
        System.out.println("Русские согласные, входящие ровно в одно слово: " + result);
    }

    private static void task6() { //Задание 6
        int size = InputValidator.readPositiveInt("Введите количество элементов в очереди: ");
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            int value = InputValidator.readInt("Элемент " + i + ": ");
            queue.add(value);
        }
        System.out.println("Очередь: " + queue);
        int i = InputValidator.readInt("Введите i: ");
        int j = InputValidator.readInt("Введите j: ");
        boolean result = QueueTasks.isEqualSegment(queue, i, j);
        System.out.println("Результат: " + result);
    }

    private static void task7_1() { //Задание 7.1
        List<Point> points = List.of(
                new Point(1, -2),
                new Point(3, 4),
                new Point(1, -2),
                new Point(2, -5)
        );
        System.out.println("Точки:");
        points.forEach(System.out::println);
        Polyline line = StreamTasks.buildPolyline(points);
        System.out.println("Результат:");
        System.out.println(line);
    }
    private static void task7_2() { //Задание 7.2
        String filename = InputValidator.readString("Введите имя файла: ");
        try {
            Map<Integer, List<String>> result = FileNameGrouping.groupByNumber(filename);
            System.out.println("Результат группировки:");
            // Красивый вывод в формате [5:[Вася, Аня], 3:[Петя]]
            String output = result.entrySet().stream()
                    .map(e -> e.getKey() + ":" + e.getValue())
                    .collect(Collectors.joining(", ", "[", "]"));
            System.out.println(output);
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}