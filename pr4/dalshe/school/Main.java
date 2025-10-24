package ru.mirea.katerina.pr4.dalshe.school;

public class Main {
    public static void main(String[] args) {
        Learner[] group = {
                new Schoolboy("Вася"),
                new Student("Анна"),
                new Schoolboy("Петя"),
                new Student("Мария")
        };

        System.out.println("Студенты:");
        for (Learner l : group) {
            if (l instanceof Student) {
                System.out.println(l.name);
            }
        }

        System.out.println("Школьники:");
        for (Learner l : group) {
            if (l instanceof Schoolboy) {
                System.out.println(l.name);
            }
        }
    }
}
