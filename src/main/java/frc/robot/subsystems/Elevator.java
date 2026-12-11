package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkLimitSwitch;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

//two motors
public class Elevator {
    
    SparkMax LeftMotor = new SparkMax(12, MotorType.kBrushless);
    SparkLimitSwitch TopLimit = LeftMotor.getForwardLimitSwitch();
    SparkLimitSwitch BottomLimit = LeftMotor.getReverseLimitSwitch();

    public Elevator(){
        

        
    }
}
