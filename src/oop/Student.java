package oop;
/**
 * Represents a student with name and age.
 */
public class Student {
    private String name;
    private int age;

    /**
     * Constructor to create a student.
     * @param name Student's name
     * @param age Student's age
     */
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /** @return Student's name */
    public String getName() {
        return name;
    }

    /** @return Student's age */
    public int getAge() {
        return age;
    }
}