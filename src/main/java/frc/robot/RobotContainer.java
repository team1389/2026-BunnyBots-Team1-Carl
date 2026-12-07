package frc.robot;



import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.ArmCMD;
import frc.robot.subsystems.ArmSubsystem;

import static edu.wpi.first.units.Units.Degrees;



public class RobotContainer {
    //Define controller ports | DO NOT TOUCH |
    final CommandXboxController manipController = new CommandXboxController(1);
    //final CommandXboxController driveController = new CommandXboxController(0);

    public ArmSubsystem armSubsystem = new ArmSubsystem();


    public RobotContainer() {
        configureBindings();
    }


    private void configureBindings() {
 
    manipController.a().onTrue(new ArmCMD(armSubsystem, () -> Degrees.of(71)));

    manipController.b().onTrue(new ArmCMD(armSubsystem, () -> Degrees.of(102)));

    manipController.x().onTrue(new ArmCMD(armSubsystem, () -> Degrees.of(38)));

    manipController.y().onTrue(new ArmCMD(armSubsystem, () -> Degrees.of(153)));

    manipController.povUp().whileTrue(new ArmCMD(armSubsystem, () -> Degrees.of(160)));
    manipController.povDown().whileTrue(new ArmCMD(armSubsystem, () -> Degrees.of(0)));

    }



}