
package frc.robot.commands;

import frc.robot.subsystems.IntakeSubsystem;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;

public class IntakeCmd extends Command {
    public IntakeSubsystem IntakeSubsystem;
    private final double speed; 

    public IntakeCmd(IntakeSubsystem IntakeSubsystem, double speed) {
        this.IntakeSubsystem = IntakeSubsystem;
        this.speed = speed;
    }

    public void initialize(){
        //put things that need to be initialized here (such as a timer). No need to @Override.
    }

    @Override
    public void execute() {
        //This gets called when the command does. 
        IntakeSubsystem.setSpeed(speed);
        SmartDashboard.putNumber("targetSpeed", 1);
    }

    @Override
    public void end(boolean interrupted) {
        //this gets called when the input stops being given. 
        IntakeSubsystem.stop();
        SmartDashboard.putNumber("targetSpeed", 0);
    }

    @Override
    public boolean isFinished(){
        //If true is returned, the command will stop being run. Can be used to check if a encoder is at right place or limit switch is press (for example)
        return false;
    }
}
