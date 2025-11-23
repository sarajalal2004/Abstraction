package com.ga.exc1;

abstract public class Person implements IPerson{
    private String firstName;
    private String lastName;
    private String role;

    public Person(String firstName, String lastName, String role){
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
    }

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public String getRole() {
        return role;
    }

    @Override
    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String getLastName() {
        return lastName;
    }

    @Override
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    abstract public String toString();

    public void currentlyDone(){
        System.out.println("I am a person currently enjoy the life");
    }
}
