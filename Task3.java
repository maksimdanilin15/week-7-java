package com.example.samor;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task3_FileSearch {
    public static void main(String[] args) {
        // Ищем прямо в корне текущего проекта
        Path dir = Paths.get(".").toAbsolutePath().normalize();
        String query = "hello";

        try {
            List<Path> found = searchFiles(dir, query);
            System.out.println("Поиск в: " + dir);
            System.out.println("Запрос: " + query);
            found.forEach(System.out::println);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Path> searchFiles(Path dir, String query) throws IOException {
        String q = query.toLowerCase(Locale.ROOT);
        try (Stream<Path> walk = Files.walk(dir)) {
            return walk
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString()
                                    .toLowerCase(Locale.ROOT).contains(q)
                            || contentContains(p, q))
                    .collect(Collectors.toList());
        }
    }

    private static boolean contentContains(Path file, String queryLower) {
        try (Stream<String> lines = Files.lines(file)) {
            return lines.anyMatch(line ->
                    line.toLowerCase(Locale.ROOT).contains(queryLower));
        } catch (IOException | UncheckedIOException e) {
            return false; // бинарные/недоступные файлы пропускаем
        }
    }
}
