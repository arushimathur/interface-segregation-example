package com.example;

/**
 * Segregated interface for sleeping capability
 * This follows ISP by separating concerns
 */
public interface Sleepable {
    void sleep();
}