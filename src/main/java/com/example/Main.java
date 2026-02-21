package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demonstrating Interface Segregation Principle");
        System.out.println("==============================================");
        System.out.println();

        // Part 1: ISP Violation
        System.out.println("PART 1: ISP VIOLATION");
        System.out.println("--------------------");
        System.out.println("Using the bloated Worker interface:");
        System.out.println();

        Worker human = new Human("Alice");
        System.out.println("Human Worker:");
        human.work();
        human.eat();
        human.sleep();
        human.recharge();
        System.out.println();

        Worker robot = new Robot("RoboX-2000");
        System.out.println("Robot Worker:");
        robot.work();
        robot.eat();      // Violation: Robot doesn't need to eat
        robot.sleep();    // Violation: Robot doesn't need to sleep
        robot.recharge();
        System.out.println();

        System.out.println("PROBLEM: Robot is forced to implement eat() and sleep()");
        System.out.println("which don't apply to robots! This violates ISP.");
        System.out.println();

        // Part 2: ISP Compliant
        System.out.println("PART 2: ISP COMPLIANT DESIGN");
        System.out.println("----------------------------");
        System.out.println("Using segregated interfaces:");
        System.out.println();

        ProperHuman properHuman = new ProperHuman("Bob");
        System.out.println("Proper Human (implements Workable, Eatable, Sleepable):");
        properHuman.work();
        properHuman.eat();
        properHuman.sleep();
        System.out.println();

        ProperRobot properRobot = new ProperRobot("RoboY-3000");
        System.out.println("Proper Robot (implements Workable, Rechargeable):");
        properRobot.work();
        properRobot.recharge();
        System.out.println();

        System.out.println("SOLUTION: Each class implements only the interfaces");
        System.out.println("it actually needs. No forced implementations!");
        System.out.println();

        // Demonstrate using segregated interfaces
        System.out.println("PART 3: USING SEGREGATED INTERFACES");
        System.out.println("-----------------------------------");
        
        Workable[] workers = {properHuman, properRobot};
        System.out.println("All workers can work:");
        for (Workable worker : workers) {
            worker.work();
        }
        System.out.println();

        Eatable[] eaters = {properHuman};
        System.out.println("Only proper humans can eat:");
        for (Eatable eater : eaters) {
            eater.eat();
        }
        System.out.println();

        Rechargeable[] rechargeables = {properRobot};
        System.out.println("Only robots can be recharged:");
        for (Rechargeable rechargeable : rechargeables) {
            rechargeable.recharge();
        }
    }
}