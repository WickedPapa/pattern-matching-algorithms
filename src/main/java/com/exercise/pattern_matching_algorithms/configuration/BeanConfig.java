package com.exercise.pattern_matching_algorithms.configuration;

import com.exercise.pattern_matching_algorithms.service.BoyerMoorePatternMatchingServiceImpl;
import com.exercise.pattern_matching_algorithms.service.PatternMatchingService;
import com.exercise.pattern_matching_algorithms.service.SimplePatternMatchingServiceImpl;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(PatternMatchingProperties.class)
public class BeanConfig {

    @Bean
    public PatternMatchingService sortingService(PatternMatchingProperties properties) {
        return switch (properties.implementation()) {
            case BOYER_MOORE -> new BoyerMoorePatternMatchingServiceImpl();
            case SIMPLE_PATTERN_MATCHING -> new SimplePatternMatchingServiceImpl();
        };
    }
}
