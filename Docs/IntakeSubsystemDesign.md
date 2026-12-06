# Intake

## Hardware

- Actuators: 1 NEO Vortex Brushless Motor
- Encoders: Built-in to the motor (?)
- CAN IDs: 1

## Capabilities

- Intake and outtake the carrots using several rollers driven by one motor

## Key Parameters

- None parameters, speed values are hardcoded into commands
- PID Constants: kP=0.x, kI=0.y, kD=0.z

## Code files

- Subsystem: src/main/java/frc/subsystems/IntakeSubsytem.java
- Commands: 
    - src/main/java/frc/command/IntakeCmd.java
    - src/main/java/frc/command/OuttakeCmd.java

## Vendor Dependencies

- REVLib: Used to interface with the NEO Votrex Motors

## Test

- Run the intake and outtake commands and see if the robot can successfully pick up and dispense the carrots 

## Common Issues

- Simulation is not working

## Notes 

- We still need to test if the commands work on the actual robot

## References

- CAD design: https://cad.onshape.com/documents/5c6bf9fdcc72f4a5d25dd816/w/b55c5bad3b0ebceac0964f26/e/1e23a85558d9cff0cfeb4457
- Documentation: https://docs.revrobotics.com/brushless/spark-flex/overview
- Examples: https://github.com/REVrobotics/REVLib-Examples