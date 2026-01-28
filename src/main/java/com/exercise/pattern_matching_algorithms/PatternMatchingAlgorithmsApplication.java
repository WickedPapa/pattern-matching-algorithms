package com.exercise.pattern_matching_algorithms;

import com.exercise.pattern_matching_algorithms.service.PatternMatchingService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@RequiredArgsConstructor
public class PatternMatchingAlgorithmsApplication {

	private final PatternMatchingService patternMatchingService;

	public static void main(String[] args) {
		SpringApplication.run(PatternMatchingAlgorithmsApplication.class, args);
	}

	@Bean
	public ApplicationRunner startupRunner() {
		String text = "Hello World! Welcome to the world of Pattern Matching Algorithms. Pattern matching is fun!";
		String pattern = "world of";
		String patternNotFound = "notfound";
		return args -> {
			System.out.println("------------------------------------------------------------------------");
			System.out.println("WELCOME TO PATTERN MATCHING ALGORITHM IMPLEMENTATION");
			System.out.println("Using implementation: " + patternMatchingService.implementationName());
			System.out.println("You can change the implementation in the application.yaml");
			System.out.println("------------------------------------------------------------------------");
			patternMatchingService.printInfoFindFirstIndexOfPattern(text, pattern);
			System.out.println();
			patternMatchingService.printInfoFindFirstIndexOfPattern(text, patternNotFound);
		};

	}
}
