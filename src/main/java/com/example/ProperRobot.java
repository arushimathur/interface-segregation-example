package com.example;

/**
 * Compliant implementation - Robot only implements interfaces it needs
 * Robots can work and recharge (but not eat or sleep)
 */
public class ProperRobot implements Workable, Rechargeable {
    private String modelName;

    public ProperRobot(String modelName) {
        this.modelName = modelName;
    }

    @Override
    public void work() {
        System.out.println(modelName + " is performing tasks...");
    }

    @Override
    public void recharge() {
        System.out.println(modelName + " is recharging battery...");
    }
}