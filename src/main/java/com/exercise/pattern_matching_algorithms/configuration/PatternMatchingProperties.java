package com.exercise.pattern_matching_algorithms.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "pattern-matching")
public record PatternMatchingProperties(PatternMatchingImplementation implementation) {}