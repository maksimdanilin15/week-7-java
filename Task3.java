package com.example.demo2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task3_FileSearch {
    public static void main(String[] args) throws IOException {
        Path dir = Paths.get("C:/Users/You/IdeaProjects/demo2"); // ваша директория
        String query = "hello";

        List<Path> found = searchFiles(dir, query);
        found.forEach(System.out::println);
    }

    public static List<Path> searchFiles(Path dir, String query) throws IOException {
        try (Stream<Path> walk = Files.walk(dir)) {
            return walk
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().toLowerCase().contains(query.toLowerCase())
                              || contentContains(p, query))
                    .collect(Collectors.toList());
        }
    }

    private static boolean contentContains(Path file, String query) {
        try {
            return Files.lines(file)
                    .anyMatch(line -> line.toLowerCase().contains(query.toLowerCase()));
        } catch (IOException e) {
            return false; // бинарные/недоступные файлы пропускаем
        }
    }
}
