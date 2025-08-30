package com.tetra.drools.model;

import java.util.Arrays;
import java.util.List;

public class Dictionary {
    private List<String> allowedWords;

    public Dictionary(String... words) {
        this.allowedWords = Arrays.asList(words);
    }

    public List<String> getAllowedWords() {
        return allowedWords;
    }
}