package com.elevator.application.dispatch;

import com.elevator.application.components.Direction;
import com.elevator.application.components.ElevatorCar;

import java.util.List;

public interface DispatchingStrategy {
    ElevatorCar selectElevator(List<ElevatorCar> elevators, int floor, Direction direction);
}
