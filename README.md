# Lab-Assignment-2-State-Design-Pattern

![UML Diagram](UML_DIAGRAM.png)

## Problem Scenario
A vending machine must manage multiple states: Idle, ItemSelected, Dispensing, and OutOfOrder. Each state has specific rules that determine which operations are allowed. The machine also maintains item inventory and a coin balance. The previous approach used conditional checks inside a single class, which becomes hard to maintain as states grow.

This solution uses the State Pattern by defining a `VendingMachineState` interface and concrete state classes to encapsulate state-specific behavior. The `VendingMachine` delegates actions to the current state object.

## Requirements (Behavior Summary)
- Idle State: allow item selection; disallow coin insertion and dispensing.
- ItemSelected State: allow coin insertion and dispensing; disallow item selection.
- Dispensing State: disallow all operations; return to Idle after dispensing.
- OutOfOrder State: disallow all operations.

## UML Diagram
See the image at the top of this README.

## Source Codes Solution
Core classes and interfaces:
- [VendingMachineState.java](VendingMachineState.java)
- [VendingMachine.java](VendingMachine.java)
- [IdleState.java](IdleState.java)
- [ItemSelectedState.java](ItemSelectedState.java)
- [DispensingState.java](DispensingState.java)
- [OutOfOrderState.java](OutOfOrderState.java)

Key design notes:
- `VendingMachine` holds inventory, balance, and the current state, and delegates actions to it.
- Each state class implements `VendingMachineState` and enforces its allowed operations.
- Dispensing automatically transitions back to Idle after completion.