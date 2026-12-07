package frc.robot.subsystems;

import frc.robot.Constants.DriveTrainConstants;
import frc.robot.RobotContainer;

import com.ctre.phoenix6.hardware.Pigeon2;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.sim.SparkMaxSim;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.kinematics.DifferentialDriveOdometry;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructPublisher;
import edu.wpi.first.util.datalog.DataLog;
import edu.wpi.first.util.datalog.DoubleLogEntry;
import edu.wpi.first.wpilibj.DataLogManager;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.simulation.DifferentialDrivetrainSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

@Logged
// drive train motors
public class DriveTrain extends SubsystemBase {

  // private final Constants constants = new Constants();

  private DifferentialDrive differentialDrive;
  // also this is not how we normally declare controllers but Ig it works.
  private final CommandXboxController xboxController = new CommandXboxController(0);

  private final SparkMax leftfollower = new SparkMax(DriveTrainConstants.leftFollowerID, MotorType.kBrushless);
  private final SparkMax leftLeader = new SparkMax(DriveTrainConstants.leftLeaderID, MotorType.kBrushless);
  private final SparkMax rightfollower = new SparkMax(DriveTrainConstants.rightFollowerID, MotorType.kBrushless);
  private final SparkMax rightLeader = new SparkMax(DriveTrainConstants.rightLeaderID, MotorType.kBrushless);

  // we should probably initailize controllers this way more often.
  private RelativeEncoder leftLeaderEncoder = leftLeader.getEncoder();
  private RelativeEncoder rightLeaderEncoder = rightLeader.getEncoder();

  // how we enter data for advantage scope
  private final DoubleLogEntry leftLeaderSpeed;

  // when using YAGSL we don't have to do this it is done seperately.
  private final Pigeon2 gyro = new Pigeon2(DriveTrainConstants.kPigeonId);

  private final DifferentialDriveOdometry odometry;

  // reading pose not my code it works tho.
  private final StructPublisher<Pose2d> posePublisher = NetworkTableInstance.getDefault()
      .getStructTopic("DriveTrain/Pose", Pose2d.struct).publish();

  // simulate the differential drive train
  private final DifferentialDrivetrainSim drivetrainSim = new DifferentialDrivetrainSim(DCMotor.getNEO(2)/* 2 a side */,
      DriveTrainConstants.kDriveGearRatio,
      7.5,
      50,
      DriveTrainConstants.kWheelDiameter / 2,
      DriveTrainConstants.kRobotWidth,
      null);

  // simulating sparkmaxs so that we can use the encoders
  private final SparkMaxSim leftLeaderSim = new SparkMaxSim(leftLeader, DCMotor.getNEO(2));
  private final SparkMaxSim rightLeaderSim = new SparkMaxSim(rightLeader, DCMotor.getNEO(2));

  public DriveTrain(
      CommandXboxController driveController) {

    differentialDrive = new DifferentialDrive(leftLeader, rightLeader);
    setDefaultCommand(joyStickSpeed());

    DataLog log = DataLogManager.getLog();
    leftLeaderSpeed = new DoubleLogEntry(log, "leftLeaderSpeed");

    // wpilib function that gives us our odometry readings. To know our direction
    // and distance convered.
    odometry = new DifferentialDriveOdometry(gyro.getRotation2d(), getLeftDistanceInMeters(),
        getRightDistanceInMeters());

  }

  public Command joyStickSpeed() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return run(
        () -> {
          runMotor(xboxController.getLeftY() * -0.75, xboxController.getRightX() * -0.75); // why are we multiplying it by
                                                                                         // -0.5??

          /* one-time action goes here */
        });
  }

  // SparkMax rightfollower;
  // rightfollower.configure(
  // new com.revrobotics.spark.config.SparkMaxConfig().follow(leftleader),
  // com.revrobotics.spark.SparkBase.ResetMode.kResetSafeParameters,
  // com.revrobotics.spark.SparkBase.PersistMode.kPersistParameters
  // );
  public void runMotor(double speed, double rotation) {
    // This passes the joystick values into WPILib's arcade drive math
    differentialDrive.arcadeDrive(speed, rotation);
  }

  public void updateNetworkTables(NetworkTable networkTable) {
    // networkTable.getEntry("LeftMotorspeed").setDouble(State);
  }

  // Distance math for the wheels
  public double getLeftDistanceInMeters() {
    return (leftLeaderEncoder.getPosition() / DriveTrainConstants.kDriveGearRatio)
        * (Math.PI * DriveTrainConstants.kWheelDiameter);
  }

  public double getRightDistanceInMeters() {
    return (rightLeaderEncoder.getPosition() / DriveTrainConstants.kDriveGearRatio)
        * (Math.PI * DriveTrainConstants.kWheelDiameter);
  }

  // gives rpm Need to look at math again but me tired.
  public double getMetersPerSecToMotorRPM(double metersPerSec) {
    double wheelTurnsPerSec = metersPerSec / (Math.PI * DriveTrainConstants.kWheelDiameter);
    double wheelTurnsPerMin = wheelTurnsPerSec * 60;
    return wheelTurnsPerMin * DriveTrainConstants.kDriveGearRatio;
  }

  // get robot pose in meters, This is required for advantage scope. I think.
  public Pose2d getRobotPose2d() {
    return odometry.getPoseMeters();
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("DriveTrain/LeadMotorVelocity", leftLeader.getEncoder().getVelocity());
    // leftleader.updateNetworkTable(SwerveTable);

    // updates our odometry
    odometry.update(gyro.getRotation2d(), getLeftDistanceInMeters(), getRightDistanceInMeters());
    posePublisher.set(getRobotPose2d());
  }

  // let's get simmyyy
  @Override
  public void simulationPeriodic() {

    // @param get() reads the command the motor is given after @joyStickSpeed() and
    // RunMotor()
    // reading battery voltage cause that is how much power the wheels will be
    // running at.
    drivetrainSim.setInputs(leftLeader.get() * RobotController.getBatteryVoltage(),
        rightLeader.get() * RobotController.getBatteryVoltage());
    drivetrainSim.update(0.02);

    leftLeaderSim.iterate(
        getMetersPerSecToMotorRPM(drivetrainSim.getLeftVelocityMetersPerSecond()),
        RobotController.getBatteryVoltage(), 0.02);
    rightLeaderSim.iterate(getMetersPerSecToMotorRPM(drivetrainSim.getRightVelocityMetersPerSecond()),
        RobotController.getBatteryVoltage(), 0.02);
    gyro.getSimState().setRawYaw(drivetrainSim.getHeading().getDegrees());
  }

}
