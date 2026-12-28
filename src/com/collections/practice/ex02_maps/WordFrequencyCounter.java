package com.collections.practice.ex02_maps;

import java.util.LinkedHashMap;
import java.util.Map;

public class WordFrequencyCounter {
    public static Map<String, Integer> countWords(String text) {
        // TODO: Split on non-word characters, ignore case, and count each word.
        throw new UnsupportedOperationException("countWords() is not implemented");
    }

    public static void main(String[] args) {
        String text = "Java collections are useful. Practice Java collections every day.";
        System.out.println(countWords(text));
    }
}