# Java Collections Framework Practice

Hands-on Java exercises covering core Collections Framework concepts: `Set`, `Map`, `equals()`/`hashCode()`, Fail-Fast Iterators, `Comparable`/`Comparator`, and Grouping.

## Project Structure

```text
java-collections-practice/
├── README.md
└── src/
    └── com/collections/practice/
        ├── model/
        │   ├── Student.java
        │   └── Employee.java
        ├── ex01_sets/
        │   └── DuplicateEmailRemover.java
        ├── ex02_maps/
        │   └── WordFrequencyCounter.java
        ├── ex03_hashing/
        │   └── StudentHashSetDemo.java
        ├── ex04_iterators/
        │   └── SafeListRemovalDemo.java
        ├── ex05_sorting/
        │   └── EmployeeSortingDemo.java
        └── ex06_grouping/
            └── EmployeeGroupingDemo.java
```

## Compile

Compile all source files from the project root:

```bash
javac -d out $(find src -name "*.java")
```

## Run an Exercise

```bash
java -cp out com.collections.practice.ex01_sets.DuplicateEmailRemover
```
