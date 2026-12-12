// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkMaxAlternateEncoder;
import com.revrobotics.RelativeEncoder;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.revrobotics.spark.SparkLowLevel.MotorType;

//check positon and if else if if higher than this position else if lower
//Motor 10-20 is clawSubsystem 
public class ClawSubsystem extends SubsystemBase {
  private SparkMax  clawmotor = new SparkMax(15, MotorType.kBrushless);

  // private RelativeEncoder clawRelativeEncoder = clawmotor.getAlternateEncoder(); 
  // double clawencoder =  clawRelativeEncoder.getPosition();
  double clawencoder = clawmotor.getEncoder().getPosition();
  // private RelativeEncoder clawencoder;

  /** Creates a new ExampleSubsystem. */
  public ClawSubsystem() {
   
    // clawencoder.getPosition();

  }

   public void runClaw(double speed){
    clawmotor.set(speed);
  }

  public Command runMotor(double speed) {
    return run(() -> {
      spinmotor(speed);

    });
  }

  public void spinmotor(double clawspeed) {
    if (clawencoder > 0.1) {
      spinmotor(0);

    }  else if (clawencoder < 0.1) {
      spinmotor(clawspeed);

    }

    clawmotor.set(clawspeed);

  }

  // public double getPosition() {
  // return clawencoder.getPosition();

  // }

  // public void position() {
  // if (position > 10) {
  // clawmotor.set(0);

  // }

  // else if {
  // (position < 10)
  // clawmotor.set(1);

  // }

  // else {
  // clawmotor.set(0);
  //

  // }

  // else motor.

  // }

  public void stopMotor() {
    clawmotor.set(0);
  }

  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a
   * digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }

  public void Runclaw() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'Runclaw'");
  }
}
