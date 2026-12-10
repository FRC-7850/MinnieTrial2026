// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public final  class ElevatorConstants {
    //the k seen in these constants means constant or (gains), an elevator needs more power because
    //its heavier compared to other mechanisms, so the PID formula needs custom numbers tailored to the robot 
    public static final int LeftElevatorleader = 20;
    public static final int RightElevatorleader = 22;
    public static final int LeftElevatorMotor = 20;
    public static final int RightElevatorMotor = 22;
    public static final int ElevatorSetpoint = 0;
    public static final double ElevatorMaxSetpoint = 0;
    public static final double ElevatorMinSetpoint = 0;
    public static final double kv = 0;
    public static final double ka = 0;
    //accleration, extra voltage needed to speed up or slow down elevators mass
    public static final double kg = 0;
    public static final double ks = 0;
    //static friction: minimum voltage needed to overcome friction
   
    public static final double kp = 0;
    //- proportional P in PId
    public static final double ki= 0;
    public static final double kd = 0;
   //these are all gains (tuning numbers)
   
  
  }
    
    

  
  
}
