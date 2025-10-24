package ru.mirea.katerina.pr4.dalshe.school;

abstract class Learner {
    protected String name;

    public Learner(String name) {
        this.name = name;
    }

    public abstract String getType();
}

