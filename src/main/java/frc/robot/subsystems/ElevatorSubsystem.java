package frc.robot.subsystems;

import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.interpolation.InverseInterpolator;
import edu.wpi.first.math.trajectory.TrapezoidProfile;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.LimitSwitchConfig;
import com.revrobotics.sim.SparkLimitSwitchSim;
import com.revrobotics.spark.SparkLimitSwitch;
import com.revrobotics.spark.config.SparkParameters;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.Constants;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.motorcontrol.Spark;

import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.hal.EncoderJNI;
import edu.wpi.first.wpilibj2.command.PIDCommand;

//two motors

// shuffleboard info goes here - none currently
public class ElevatorSubsystem extends SubsystemBase {

  // not defined
  // where is the follower one.
  private final SparkMax LeftElevatorMotor = new SparkMax(20, MotorType.kBrushless);
  private final SparkMax RightElevatorMotor = new SparkMax(22, MotorType.kBrushless); //follower motor
  
  private final SparkLimitSwitch TopSwitch = LeftElevatorMotor.getForwardLimitSwitch();
  private final SparkLimitSwitch BottomSwitch = LeftElevatorMotor.getReverseLimitSwitch();

  private void WhateverMotorLeft(double ElevatorMotorspeed) {

    if (ElevatorMotorspeed > 0) {
      if (TopSwitch.isPressed()) {
        LeftElevatorMotor.set(0);
      } else {
        LeftElevatorMotor.set(ElevatorMotorspeed);
      }
    } else {
      if (BottomSwitch.isPressed()) {
        LeftElevatorMotor.set(0);
      } else {
        LeftElevatorMotor.set(ElevatorMotorspeed);
      }
    }

  }

  public Command runMotor(double speed) {
    return run(() -> {
      WhateverMotorLeft(speed);
    });
  }

  // public Command runMotor(double speed) {
  // return
  // run(()-> {WhateverMotorLeft(speed);
  // });

  // public Command runMotor() {

  // return

  // run(() -> {
  // WhateverMotorLeft(Xbox.getRightY());;

  // });
  // }

  public ElevatorSubsystem() {

    // Xbox = XboxC;
    // setDefaultCommand(runMotor());

  }

}
