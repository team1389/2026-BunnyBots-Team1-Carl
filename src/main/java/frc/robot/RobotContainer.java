package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

//import com.pathplanner.lib.commands.PathPlannerAuto;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.IntakeCmd;
import frc.robot.commands.OuttakeCmd;
import frc.robot.subsystems.IntakeSubsystem;



public class RobotContainer {
    //Define controller ports | DO NOT TOUCH |
    final CommandXboxController manipController = new CommandXboxController(0);

    //Define all subsystems using "IntakeSubsystem IntakeSubsystem = new IntakeSubsystem();"
    public IntakeSubsystem intakeSubsystem;

    //Creates Bindings for controllers
    public RobotContainer() {
        intakeSubsystem = new IntakeSubsystem();

        configureBindings();
    }


    private void configureBindings() {
        /*
        Command driveFieldOrientedDirectAngle      = drivebase.driveFieldOriented(driveDirectAngle);
        Command driveFieldOrientedAnglularVelocity = drivebase.driveFieldOriented(driveAngularVelocity);
        Command driveRobotOrientedAngularVelocity  = drivebase.driveFieldOriented(driveRobotOriented);
        Command driveSetpointGen = drivebase.driveWithSetpointGeneratorFieldRelative(
            driveDirectAngle);

        drivebase.setDefaultCommand(driveFieldOrientedAnglularVelocity);
        //EDIT YOUR COMMANDS HERE_______________________________________________________________________________________________________________________________
        driveController.a().onTrue((Commands.runOnce(drivebase::zeroGyro)));
         */
        //PUT YOUR COMMANDS in here! Default commands go first.  
        manipController.leftTrigger().whileTrue(new IntakeCmd(intakeSubsystem, 1));
        manipController.rightTrigger().whileTrue(new IntakeCmd(intakeSubsystem, -1));


    }

    public Command getAutonomousCommand() {
        // AUTOS not PATHS in path planner should be called here
        //return new PathPlannerAuto("AutoName");
        return null;
    }


}