# Pen
A small Java demo where opening/closing and refill behavior are interchangeable via strategies, and pens are created via a factory.

## Features
- Create pens by `type` (`ball_pen`, `gel_pen`, `ink_pen`) and `color`
- Choose an opening mechanism by `openType` (`click`, `cap`)
- Enforce a start/stop lifecycle: `write()` works only after `start()`
- Refill updates the pen’s ink color using the selected refill strategy

## Design Patterns
- Strategy Pattern: `OpenStrategy` and `RefillStrategy` encapsulate interchangeable behaviors
- Factory Pattern: `PenFactory` selects and constructs the right `Pen`, `OpenStrategy`, and `RefillStrategy`
- Template Method (lightweight): `Pen.write()` controls the lifecycle check, while subclasses implement `writeInternal()`

## System Concepts
- `Pen` is the core abstraction holding state (`color`, `isStarted`) and delegating behavior to strategies
- `OpenStrategy` defines how the pen is started/closed (`ClickStrategy`, `CapStrategy`)
- `RefillStrategy` defines how the pen is refilled (`BallRefillStrategy`, `GelRefillStrategy`, `InkRefillStrategy`)
- `Pen.write()` guards against writing before `start()` and then delegates the actual message to `writeInternal()`
- Only refill strategies can change color through `Pen.setColorInternal()`

## Class Diagram

![alt text](Pen.png)

## Usage
```java
Pen pen = PenFactory.getPen("gel_pen", "blue", "click");

pen.write();
pen.start();
pen.write();
pen.close();

pen.refill("red");
pen.start();
pen.write();
pen.close();
```

## Running
From the project directory:
```bash
javac *.java
java Main
```

## Example Output
```text
Cannot write. Please start the pen first.
Clicking pen to open
Writing sharply with Gel Pen in blue
Clicking pen to close
Refilling Gel Pen with red ink
Clicking pen to open
Writing sharply with Gel Pen in red
Clicking pen to close
```

## Key Design Principles
- Compose behaviors via interfaces (`OpenStrategy`, `RefillStrategy`) instead of hard-coding logic
- Keep responsibilities separated: `Pen` owns lifecycle/state, strategies own mechanism details
- Open/Closed principle: add new pens/strategies without modifying existing `Pen` logic
- Encapsulation: color changes are controlled through `Pen` to prevent arbitrary mutation
