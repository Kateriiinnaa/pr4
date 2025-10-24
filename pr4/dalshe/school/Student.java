package ru.mirea.katerina.pr4.dalshe.school;

public class Student extends Learner {
    public Student(String name) { super(name); }
    @Override public String getType() { return "Студент"; }
}

