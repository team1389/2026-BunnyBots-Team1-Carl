

package frc.robot.subsystems;


import com.revrobotics.spark.*;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;

public class IntakeSubsystem extends SubsystemBase{
    //private TalonFX IntakeMotor = new TalonFX(RobotMap.IntakeCanID);
    private SparkFlex IntakeMotor; //   I dont know if we have to use sparkflex or sparkmax
    //private SparkFlexConfig motorConfig;
    public IntakeSubsystem() {
        
       /* motorConfig = new SparkFlexConfig();
        motorConfig.encoder
        .positionConversionFactor(1)
        .velocityConversionFactor(1);*/
        IntakeMotor = new SparkFlex(RobotMap.IntakeCanID, MotorType.kBrushless);
    }

    public void setSpeed(double intakeSpeed){
        IntakeMotor.set(intakeSpeed);
    }
    public void stop(){
        IntakeMotor.set(0);
    }
}


