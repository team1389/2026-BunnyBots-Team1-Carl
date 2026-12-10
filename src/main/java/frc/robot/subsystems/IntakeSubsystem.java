

package frc.robot.subsystems;


import com.revrobotics.spark.*;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;

public class IntakeSubsystem extends SubsystemBase{
    private SparkFlex IntakeMotor; //   I dont know if we have to use sparkflex or sparkmax
    public IntakeSubsystem() {
        
        IntakeMotor = new SparkFlex(RobotMap.IntakeCanID, MotorType.kBrushless);
    }

    public void setSpeed(double intakeSpeed){
        IntakeMotor.set(intakeSpeed);
    }
    public void stop(){
        IntakeMotor.set(0);
    }
}


