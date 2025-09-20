package com.elevator.application.dispatch;

import com.elevator.application.components.Direction;
import com.elevator.application.components.ElevatorCar;

import java.util.List;

public class FirstComeFirstServeStrategy implements DispatchingStrategy {
    @Override
    public ElevatorCar selectElevator(List<ElevatorCar> elevators, int floor, Direction direction) {
        for (ElevatorCar elevator : elevators) {
            if (elevator.isIdle() || elevator.getCurrentDirection() == direction) {
                return elevator;
            }
        }
        return elevators.get((int) (Math.random() * elevators.size()));
    }
}
