# Interface Segregation Principle Example

This project demonstrates the Interface Segregation Principle (ISP) from SOLID principles using Java.

## What is ISP?

The Interface Segregation Principle states that clients should not be forced to depend upon interfaces they do not use. Instead of one large "bloated" interface, multiple smaller, focused interfaces should be used.

## The Problem

A common violation occurs when you create a large interface that multiple classes must implement, even if they don't need all the methods.

For example, a `Worker` interface with methods for `work()`, `eat()`, `sleep()`, and `recharge()`. A Robot doesn't eat or sleep, so it violates ISP by being forced to implement those methods.

## The Solution

Segregate the large interface into smaller, focused interfaces:
- `Workable` - for classes that can work
- `Eatable` - for classes that can eat
- `Sleepable` - for classes that can sleep
- `Rechargeable` - for classes that can recharge

Now each class implements only the interfaces it actually needs.

## Running the Example

### Manual Compilation
```bash
javac -source 1.8 -target 1.8 -d . src/main/java/com/example/*.java
java com.example.Main
```

### With Maven (if installed)
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.example.Main"
```

## Classes

### Violation Example
- `Worker` - Bloated interface with unrelated methods
- `Human` - Implements Worker (includes unnecessary recharge)
- `Robot` - Implements Worker (includes unnecessary eat/sleep)

### Compliant Example
- `Workable` - Interface for work capability
- `Eatable` - Interface for eating capability
- `Sleepable` - Interface for sleeping capability
- `Rechargeable` - Interface for recharging capability
- `ProperHuman` - Implements only needed interfaces
- `ProperRobot` - Implements only needed interfaces

## Output Explanation

The program demonstrates:
1. **ISP Violation**: Hard to understand why Robot needs eat/sleep methods
2. **ISP Compliant**: Each class has a clear set of responsibilities
3. **Flexibility**: Can work with Workable, Eatable, Rechargeable interfaces separately

## Benefits

✅ Classes are not forced to implement unnecessary methods  
✅ Code is more maintainable and understandable  
✅ Changes to one interface don't affect unrelated implementations  
✅ Better separation of concerns  
✅ Easier to test and mock