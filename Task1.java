package com.example.samor;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task1_MostFrequentChar {
    public static void main(String[] args) {
        String s1 = "hello world";
        String s2 = "aaa bbb cc";

        System.out.println("Дано: '" + s1 + "'");
        System.out.println("Результат: " + mostFrequent(s1));

        System.out.println("Дано: '" + s2 + "'");
        System.out.println("Результат: " + mostFrequent(s2));
    }

    public static List<Object> mostFrequent(String s) {
        if (s == null || s.isEmpty()) {
            return Arrays.asList(null, 0L);
        }

        Map.Entry<Character, Long> entry = s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);

        if (entry == null) {
            return Arrays.asList(null, 0L);
        }

        return Arrays.asList("'" + entry.getKey() + "'", entry.getValue());
    }
}
