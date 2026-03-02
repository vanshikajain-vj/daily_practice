package org.example.immutableclass;

public final class Student {

    private final String name;
    private final int rollNumber;

    // Constructor
    public Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    // Only getters
    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }
}
