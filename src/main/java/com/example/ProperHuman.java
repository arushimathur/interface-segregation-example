package com.example;

/**
 * Compliant implementation - Human only implements interfaces it needs
 * Humans can work, eat, and sleep (but not recharge)
 */
public class ProperHuman implements Workable, Eatable, Sleepable {
    private String name;

    public ProperHuman(String name) {
        this.name = name;
    }

    @Override
    public void work() {
        System.out.println(name + " is working...");
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating food...");
    }

    @Override
    public void sleep() {
        System.out.println(name + " is sleeping...");
    }
}