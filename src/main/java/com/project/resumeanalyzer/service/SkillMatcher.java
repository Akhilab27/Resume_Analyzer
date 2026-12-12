package com.project.resumeanalyzer.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class SkillMatcher {

    // Load keywords from file
    public static List<String> loadKeywords(String filePath) throws Exception {
        List<String> keywords = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;

        while ((line = reader.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                keywords.add(line.trim().toLowerCase());
            }
        }

        reader.close();
        return keywords;
    }

    // True only if the skill appears as a whole word (not inside another word)
    public static boolean containsSkill(String text, String skill) {
        String regex = "(?<![a-z0-9])" + Pattern.quote(skill) + "(?![a-z0-9])";
        return Pattern.compile(regex, Pattern.CASE_INSENSITIVE).matcher(text).find();
    }

    // Count matching skills
    public static int countMatches(String text, List<String> keywords) {

        int count = 0;

        for (String skill : keywords) {
            if (containsSkill(text, skill)) {
                count++;
            }
        }

        return count;
    }
}