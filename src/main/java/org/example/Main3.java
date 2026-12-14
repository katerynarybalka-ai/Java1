package org.example;

import java.util.*;

public class Main3 {

    static void main() {

        List<String> names = new ArrayList<>();
        names.add("Sheldon");
        names.add("Amy");
        names.add("Leonard");
        names.add("Penny");
        names.add("Howard");

        for (String name : names) {
            System.out.println(name);
        }

        names.remove("Howard");

        names.size();
        System.out.println(names.size());

        names.contains("Howard");
        System.out.println(names.contains("Howard"));

        Map<String, Integer> grades = new HashMap<>();
        grades.put("Sheldon", 12);
        grades.put("Amy", 10);
        grades.put("Leonard", 11);
        grades.put("Penny", 7);
        grades.put("Howard", 9);
        grades.put("Amy", 11);

        for (Map.Entry student : grades.entrySet()) {
            System.out.println(student.getKey() + " : " + student.getValue());
        }

        double average = grades.values()
                .stream()
                .mapToInt(grade -> grade)
                .average()
                .orElse(0.0);

        System.out.println("Average grade: " + average);

        int maxGrade = Collections.max(grades.values());

        grades.entrySet()
                .stream()
                .filter(student -> student.getValue() == maxGrade)
                .forEach(student ->
                        System.out.println(student.getKey() + " : " + student.getValue())
                );


    }

}
