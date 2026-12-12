// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.Second;
import static edu.wpi.first.units.Units.Meters;
import edu.wpi.first.math.util.Units;

import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.Second;
import static edu.wpi.first.units.Units.Meters;
import edu.wpi.first.math.util.Units;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide
 * numerical or boolean
 * constants. This class should not be used for any other purpose. All constants
 * should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>
 * It is advised to statically import this class (or one of its inner classes)
 * wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
    public static final int kOperatorControllerPort = 1;
  }
public static class ElevatorConstants {
  public final static int LeftLiftmotorID = 22;
  public final static int RightLiftmotorID = 20;  
  public final static double elevatorKp = 0; // need calu PID Control
  public final static double elevatorKi = 0; // need calu PID Control
  public final static double elevatorKd = 0; // need calu PID Control
  public final static double elevatorKs = 0; // need calu static friction voltage
  public final static double elevatorKg = 0; // need calu gravity compensation voltage
  public final static double elevatorKV = 0; // need calu velocity feedforward
  public final static double elevatorKa = 0;  // need calu acceleration feedforward
  public final static double elevatorMaxVelocity = 0; // need calu max speed
  public final static double elevatorMaxAcceleration = 0; // need calu max acceleration 
  public final static double elevatorRampRate = 0; // need calu output ramp time
  public final static double kElevatorGearing = 0.1; // need calu gearbox ratio
  public final static double kElevatorCarrigeMass = 0.1; // need calu weighing in kg
 /*  public static final double  kMaxVelocity = Meters.of(0).per(Second).in(MetersPerSecond);
 public static final double kMaxAcceleration = Meters.of(0).per(Second).in(MetersPerSecond); */
 public static final double kElevatorDrumRadius = Units.inchesToMeters(2.0); // need calu find (inches -> meters)
public static final double kElevatorMaxHeightMeters = 1.0; // <- find calculations max travel height
public static final double kElevatorMinHeightMeters = 0; // <- Find calculations min travel height 
}

  public static class DriveTrainConstants {

    public static final int kPigeonId = 9; 
    
    public static final int leftFollowerID = 4;
    public static final int leftLeaderID = 2;
    public static final int rightFollowerID = 8;
    public static final int rightLeaderID = 6;

    public static final double kDriveGearRatio = 8.46; 
    
    //units are in meters
    public static final double kWheelDiameter = 0.1; 
    public static final double kRobotWidth = 0.5; 


  }

  public static class Elevator {
  
    
  }

}
