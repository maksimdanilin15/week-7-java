package com.example.samor;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task1_MostFrequentChar {
    public static void main(String[] args) {
        String s1 = "hello world";
        String s2 = "aaa bbb cc";

        System.out.println(s1 + " -> " + mostFrequent(s1));
        System.out.println(s2 + " -> " + mostFrequent(s2));
    }

    public static Map.Entry<Character, Long> mostFrequent(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        return s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);
    }
}
