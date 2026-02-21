package com.example;

/**
 * Robot class implements Worker interface but violates ISP.
 * Robot is forced to implement eat() and sleep() methods even though
 * it doesn't need these operations.
 */
public class Robot implements Worker {
    private String modelName;

    public Robot(String modelName) {
        this.modelName = modelName;
    }

    @Override
    public void work() {
        System.out.println(modelName + " is performing tasks...");
    }

    @Override
    public void eat() {
        // Robot doesn't eat - this is a violation!
        // We're forced to implement this but it doesn't make sense
        System.out.println(modelName + " doesn't eat. This method is useless.");
    }

    @Override
    public void sleep() {
        // Robot doesn't sleep - this is a violation!
        // We're forced to implement this but it doesn't make sense
        System.out.println(modelName + " doesn't sleep. This method is useless.");
    }

    @Override
    public void recharge() {
        System.out.println(modelName + " is recharging battery...");
    }
}