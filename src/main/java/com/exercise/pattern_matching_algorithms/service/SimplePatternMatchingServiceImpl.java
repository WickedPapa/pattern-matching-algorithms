package com.exercise.pattern_matching_algorithms.service;

import java.util.HashMap;
import java.util.Map;

public class SimplePatternMatchingServiceImpl implements PatternMatchingService {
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

        for (int i = 0; i < textLength - patternLength; i++) {
            if (text[i] == pattern[0]) {
                int j = 1;
                while (j < patternLength && text[i + j] == pattern[j]) {
                    j++;
                }
                if (j == patternLength) {
                    return i;
                }
            }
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
