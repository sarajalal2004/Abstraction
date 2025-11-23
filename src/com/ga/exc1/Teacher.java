package com.ga.exc1;

public class Teacher extends Person{
    private double salary = 600;

    public Teacher(String firstName, String lastName, String role) {
        super(firstName, lastName, role);
    }

    public Teacher(String firstName, String lastName, String role, double salary) {
        super(firstName, lastName, role);
        this.salary = salary;
    }

    public String toString(){
        return "I am a teacher, my name: " + this.getFirstName() + " " + this.getLastName() + " ";
    }

    public void currentlyDone(){
        System.out.println("I am a Teacher currently teaching");
    }
}
