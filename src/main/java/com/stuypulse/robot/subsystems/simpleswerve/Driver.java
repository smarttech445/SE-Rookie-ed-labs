/********************** LAB - OOP SWERVE **********************/
/* Copyright (c) 2026 StuyPulse Robotics. All rights reserved.*/
/* This work is licensed under the terms of the MIT license.  */
/**************************************************************/
package com.stuypulse.robot.subsystems.simpleswerve;

public class Driver {
    private double[][] positions = {{1, 0.8, 0}, {2, 2, -90}, {3, 2, 90}, {3.6, 1.5, 0}};
    private int posNumber = 0;
    private DriveController driveC;
    private TurnController turnC;

    public Driver() {
        driveC = new DriveController();
        turnC = new TurnController();
    }

    public void advance() {
        if (posNumber < positions.length) {
            driveC.setX(positions[posNumber][0]);
            driveC.setY(positions[posNumber][1]);
            turnC.setAngleDegrees(positions[posNumber][2]);
            posNumber++;
        }
    }
}
