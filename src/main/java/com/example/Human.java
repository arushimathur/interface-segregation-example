package com.example;

/**
 * Human class implements the Worker interface.
 * This works well since humans perform all the actions.
 */
public class Human implements Worker {
    private String name;

    public Human(String name) {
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

    @Override
    public void recharge() {
        // For humans, recharge is equivalent to rest/sleep
        System.out.println(name + " is recharging energy through sleep...");
    }
}