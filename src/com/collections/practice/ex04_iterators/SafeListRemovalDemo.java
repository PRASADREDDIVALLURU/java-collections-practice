package com.collections.practice.ex04_iterators;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SafeListRemovalDemo {
    public static void removeShortNames(List<String> names, int minimumLength) {
        // TODO: Remove names shorter than minimumLength using an Iterator.
        throw new UnsupportedOperationException("removeShortNames() is not implemented");
    }

    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Ann", "Robert", "Li", "Victoria"));
        removeShortNames(names, 4);
        System.out.println(names);
    }
}