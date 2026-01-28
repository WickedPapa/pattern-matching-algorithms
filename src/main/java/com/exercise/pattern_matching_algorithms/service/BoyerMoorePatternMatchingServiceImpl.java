package com.exercise.pattern_matching_algorithms.service;

import java.util.HashMap;
import java.util.Map;

public class BoyerMoorePatternMatchingServiceImpl implements PatternMatchingService {
    @Override
    public int findFirstIndexOfPattern(char[] text, char[] pattern) {
        if (text == null || pattern == null) {
            return -1;
        }

        int textLength = text.length;
        int patternLength = pattern.length;

        if (patternLength == 0) {
            return 0;
        }

        if (patternLength > textLength) {
            return -1;
        }

        Map<Character, Integer> last = buildLastOccurrenceTable(pattern);

        int s = 0;

        while (s <= textLength - patternLength) {
            int j = patternLength - 1;

            //comparison from right to left
            while (j >= 0 && pattern[j] == text[s + j]) {
                j--;
            }

            //full match
            if (j < 0) {
                return s;
            }

            char badChar = text[s + j];
            int lastPos = last.getOrDefault(badChar, -1);
            int shift = Math.max(1, j - lastPos);
            s += shift;
        }

        return -1;
    }

    @Override
    public String implementationName() {
        return "Boyer-Moore Implementation";
    }

    private Map<Character, Integer> buildLastOccurrenceTable(char[] pattern) {
        Map<Character, Integer> table = new HashMap<>();

        for (int i = 0; i < pattern.length; i++) {
            table.put(pattern[i], i);
        }

        return table;
    }
}
