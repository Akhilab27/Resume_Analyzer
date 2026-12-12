package com.project.resumeanalyzer.service;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class SkillMatcherTest {

    @Test
    void javaShouldNotMatchInsideJavaScript() {
        List<String> keywords = List.of("java", "javascript");
        int matches = SkillMatcher.countMatches("I know JavaScript only", keywords);
        assertEquals(1, matches);
    }

    @Test
    void singleLetterCShouldNotMatchInsideOtherWords() {
        List<String> keywords = List.of("c");
        int matches = SkillMatcher.countMatches("Experience in teamwork", keywords);
        assertEquals(0, matches);
    }
}