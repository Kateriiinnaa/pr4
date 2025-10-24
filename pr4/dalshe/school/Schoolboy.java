package ru.mirea.katerina.pr4.dalshe.school;

public class Schoolboy extends Learner {
    public Schoolboy(String name) { super(name); }
    @Override public String getType() { return "Школьник"; }
}
