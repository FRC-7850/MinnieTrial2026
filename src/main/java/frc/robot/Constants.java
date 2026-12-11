// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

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
