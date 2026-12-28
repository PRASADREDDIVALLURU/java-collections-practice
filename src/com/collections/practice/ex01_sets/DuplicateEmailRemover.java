package com.collections.practice.ex01_sets;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DuplicateEmailRemover {
    public static Set<String> removeDuplicates(List<String> emails) {
        // TODO: Return unique email addresses while preserving their input order.
        throw new UnsupportedOperationException("removeDuplicates() is not implemented");
    }

    public static void main(String[] args) {
        List<String> emails = new ArrayList<>(List.of(
                "prasad@example.com",
                "john@example.com",
                "prasad@example.com",
                "maya@example.com",
                "john@example.com"));

        System.out.println(removeDuplicates(emails));
    }
}