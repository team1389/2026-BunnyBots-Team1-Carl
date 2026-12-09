package frc.robot.subsystems;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.Inches;
import static edu.wpi.first.units.Units.Pounds;
import static edu.wpi.first.units.Units.Second;
import static edu.wpi.first.units.Units.Seconds;
import static edu.wpi.first.units.Units.Volts;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;
import java.util.function.Supplier;
import yams.gearing.GearBox;
import yams.gearing.MechanismGearing;
import yams.mechanisms.config.ArmConfig;
import yams.mechanisms.positional.Arm;
import yams.motorcontrollers.SmartMotorController;
import yams.motorcontrollers.SmartMotorControllerConfig;
import yams.motorcontrollers.SmartMotorControllerConfig.TelemetryVerbosity;
import yams.motorcontrollers.remote.TalonFXWrapper;

public class ArmSubsystem extends SubsystemBase {
  private final TalonFX armMotor = new TalonFX(RobotMap.ArmCanID);
  private final SmartMotorControllerConfig armMotorConfig =
      new SmartMotorControllerConfig(this)
          .withGearing(new MechanismGearing(GearBox.fromTeeth(14,36))) 
          .withIdleMode(SmartMotorControllerConfig.MotorMode.BRAKE)
          .withStatorCurrentLimit(Amps.of(40))
          .withMotorInverted(true)
          .withClosedLoopRampRate(Seconds.of(0.25)) //fix
          .withClosedLoopController(
              new ProfiledPIDController(//tune? If time
                  1.0, 0.0, 0.0, 
                  new Constraints(
                    Math.toRadians(10), 
                    Math.toRadians(20))))
          .withControlMode(SmartMotorControllerConfig.ControlMode.CLOSED_LOOP); 

  private final SmartMotorController ArmSMC =
      new TalonFXWrapper(armMotor, DCMotor.getKrakenX60(1), armMotorConfig);

  private final ArmConfig armConfig =
      new ArmConfig(ArmSMC)
          .withMass(Pounds.of(7)) //Guess, fix this
          .withStartingPosition(Degrees.of(28))
          .withLength(Inches.of(26))
          .withTelemetry("armMech", TelemetryVerbosity.MID)
          .withSoftLimits(Degrees.of(5), Degrees.of(165))
          .withHardLimit(
              Degrees.of(0), Degrees.of(160)); 

  private final Arm armMech = new Arm(armConfig);

  public ArmSubsystem() {}


  public void setAngleDirect(Supplier<Angle> angle) {
    ArmSMC.setPosition(angle.get());
  }


  public Command setAngle(Supplier<Angle> angleSupplier) {
    return armMech.setAngle(angleSupplier);
  }

  public double getAngle() {
    return armMech.getAngle().in(Degrees);
  }

  public Command sysId() {
    return armMech.sysId(
        Volts.of(4.0), // maximumVoltage
        Volts.per(Second).of(0.5), // step
        Seconds.of(8.0) // duration
        );
  }

  public void stop() {
    armMotor.setVoltage(0);
  }

  @Override
  public void periodic() {
    armMech.updateTelemetry();
  }

  @Override
  public void simulationPeriodic() {
    armMech.simIterate();
  }


}