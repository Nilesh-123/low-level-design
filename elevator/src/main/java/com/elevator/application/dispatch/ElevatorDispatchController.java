package com.elevator.application.dispatch;

import com.elevator.application.components.Direction;
import com.elevator.application.observer.ElevatorObserver;

// Observer Implementation: ElevatorDispatchController
public class ElevatorDispatchController implements ElevatorObserver {
    @Override
    public void update(int floor, Direction direction) {
        // Logic to handle the floor request
    }
}
