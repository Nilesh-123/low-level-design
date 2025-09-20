package com.elevator.application.observer;

import com.elevator.application.components.Direction;

// Observer Interface
public interface ElevatorObserver {
    void update(int floor, Direction direction);
}
