package com.ga.exc1;

public class Student extends Person{
    private double GPA = 0;

    public Student(String firstName, String lastName, String role) {
        super(firstName, lastName, role);
    }

    public Student(String firstName, String lastName, String role, double GPA) {
        super(firstName, lastName, role);
        this.GPA = GPA;
    }

    public String toString() {
        return "I am a student, my name: " + this.getFirstName() + " " + this.getLastName() + " ";
    }

    public void currentlyDone(){
        System.out.println("I am a student currently learning");
    }
}
