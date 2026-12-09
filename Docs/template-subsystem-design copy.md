# Intake



## Hardware

- Actuators: 1x Kraken x60 Motor
- Encoders: Relative encoder built in
- CAN IDs: TBD

## Capabilities

- Opperate arm to rotate along a pivot driven by one motor
- Letter buttons map to pre-set angles to reach specific heights
    - X: Depot
    - A: Bottom shelf
    - B: Middle shelf
    - Y: Top shelf
- dPad to freely rotate without goal angle. Adjustment?

## Key Parameters

- Not yet tuned
- Bound to controller in port 0
- PID Constants: kP=0.x, kI=0.y, kD=0.z

## Code files

- Subsystem: src/main/java/frc/subsystems/ArmSubsystem.java
- Commands: src/main/java/frc/command/ArmCMD.java

## Vendor Dependencies

- Yet Another Mechanism System (YAMS): Mechanism library for configuring and tuning
- CTRE-Phoenix (v6): Used to define and program CTRE hardware components

## Test

- Cycle through each button/height and make sure the arm reaches the appropriate height to intake or score. 
- Check telemetry to see if the angle matches the angle called
- Make sure the arm is rotating at a good speed 
- Test dPad 

## Common Issues

Not tested
- Arm might drop with gravity
- Arm might be too fast or too slow

## Notes 

Not yet tested

## References

- CAD design: https://cad.onshape.com/documents/5c6bf9fdcc72f4a5d25dd816/w/b55c5bad3b0ebceac0964f26/e/1e23a85558d9cff0cfeb4457
- YAMS Documentation: https://yams.yassrobotics.com/documentation