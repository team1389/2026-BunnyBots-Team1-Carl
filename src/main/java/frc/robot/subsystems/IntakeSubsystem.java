

package frc.robot.subsystems;

//import com.ctre.phoenix6.controls.VoltageOut;
//import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.*;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;

public class IntakeSubsystem extends SubsystemBase{
    //private TalonFX IntakeMotor = new TalonFX(RobotMap.IntakeCanID);
    private SparkFlex IntakeMotor; //I dont know if we have to use sparkflex or sparkmax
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


