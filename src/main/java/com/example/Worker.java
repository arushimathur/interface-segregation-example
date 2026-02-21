package com.example;

/**
 * This interface violates ISP by forcing implementers to implement methods
 * they don't need. A Robot doesn't eat, and a Human doesn't recharge.
 */
public interface Worker {
    void work();
    void eat();
    void sleep();
    void recharge();
}