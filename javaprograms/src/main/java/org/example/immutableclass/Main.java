package org.example.immutableclass;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Vanshika", 101);

        System.out.println("Name: " + s1.getName());
        System.out.println("Roll Number: " + s1.getRollNumber());

    }
}
/*
Rules to Create Custom Immutable Class

To make a class immutable:
Declare class as final
Make all fields private final
Do NOT provide setter methods
Initialize fields only via constructor
 */
