package frc.robot.commands;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ArmSubsystem;


import java.util.function.Supplier;

public class ArmCMD extends Command {
  public ArmSubsystem armSubsystem;
  public Supplier<Angle> angle;


  public ArmCMD(ArmSubsystem armSubsystem, Supplier<Angle> angle) {
    this.armSubsystem = armSubsystem;
    this.angle = angle;
    addRequirements(armSubsystem);

  }

  public void initialize() {
  }

  @Override
  public void execute() {
    armSubsystem.setAngleDirect(angle);
  }

  @Override
  public void end(boolean interrupted) {
    armSubsystem.stop();
  }
  @Override
  public boolean isFinished() {
    return false;
}
}