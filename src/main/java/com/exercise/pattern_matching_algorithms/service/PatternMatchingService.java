package com.exercise.pattern_matching_algorithms.service;

import lombok.NonNull;

public interface PatternMatchingService {
    int findFirstIndexOfPattern(char[] text, char[] pattern);
    String implementationName();
    default int printInfoFindFirstIndexOfPattern(@NonNull String text, @NonNull String pattern) {
        System.out.println("TEXT: " + text);
        System.out.println("PATTERN: " + pattern);
        long start = System.nanoTime();
        int index = findFirstIndexOfPattern(text.toCharArray(), pattern.toCharArray());
        long end = System.nanoTime();
        long durationNs = end - start;
        System.out.println("THE INDEX OF THE FIRST CHAR OF THE FIRST MATCH IS (-1 if not present): " + index);
        System.out.println("Execution time: " + durationNs + " ns (" + (durationNs / 1_000_000.0) + " ms)");
        return index;
    }
}
