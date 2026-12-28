package com.collections.practice.model;

import java.util.Objects;

public class Student {
    private final int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        // TODO: Implement equals() based on the id and name fields.
        throw new UnsupportedOperationException("Student.equals() is not implemented");
    }

    @Override
    public int hashCode() {
        // TODO: Implement hashCode() consistently with equals().
        throw new UnsupportedOperationException("Student.hashCode() is not implemented");
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}