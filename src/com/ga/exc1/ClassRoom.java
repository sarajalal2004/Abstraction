package com.ga.exc1;

import java.util.ArrayList;

public class ClassRoom {
    private String className;
    private ArrayList<Student> studentList;
    private Teacher teacher;

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public ClassRoom(String className, ArrayList<Student> studentList, Teacher teacher){
        this.className =className;
        this.studentList = studentList;
        this.teacher = teacher;
    }

    private void addStudent(Student student){
        studentList.add(student);
    }

    private void removeStudent(Student student){
        studentList.remove(student);
    }
}
