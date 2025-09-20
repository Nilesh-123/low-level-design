package com.elevator.application.observer;

import com.elevator.application.components.Direction;
import com.elevator.application.dispatch.ElevatorDispatchController;
import com.elevator.application.ElevatorSystem;
import com.elevator.application.components.HallwayButtonPanel;

// Example Usage
class ObserverPatternExample {
    private final ElevatorSystem elevatorSystem;

    public ObserverPatternExample(ElevatorSystem elevatorSystem) {
        this.elevatorSystem = elevatorSystem;
    }

    public static void main(String[] args) {
        HallwayButtonPanel hallwayButtonPanel = new HallwayButtonPanel(5);
        ElevatorDispatchController controller = new ElevatorDispatchController();

        hallwayButtonPanel.addObserver(controller);
        hallwayButtonPanel.pressButton(Direction.UP);
    }
}
