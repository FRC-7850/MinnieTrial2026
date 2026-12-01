package frc.robot.subsystems;


import au.grapplerobotics.LaserCan;
import au.grapplerobotics.interfaces.LaserCanInterface.Measurement;
import au.grapplerobotics.interfaces.LaserCanInterface.RangingMode;
import au.grapplerobotics.interfaces.LaserCanInterface.RegionOfInterest;
import au.grapplerobotics.interfaces.LaserCanInterface.TimingBudget;
import frc.robot.Constants.ElevatorConstants;

import static edu.wpi.first.units.Units.Newton;




import java.io.ObjectInputFilter.Config;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.sim.SparkMaxSim;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.hal.simulation.RoboRioDataJNI;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.wpilibj.Alert;
import edu.wpi.first.wpilibj.Alert.AlertType;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.simulation.DIOSim;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.wpilibj.simulation.BatterySim;
import edu.wpi.first.wpilibj.simulation.RoboRioSim;
import static edu.wpi.first.units.Units.Meters;
import static edu.wpi.first.units.Units.RPM;
import static edu.wpi.first.units.Units.Second;
//import static au.grapplerobotics.interfaces.LaserCanInterface

//two motors
// Elevator going to be at 20s
public class OurElevatorSubsystem extends SubsystemBase {
    //setup 
    private final SparkMax LeftLiftmotor = new SparkMax(ElevatorConstants.LeftLiftmotorID, MotorType.kBrushless);
    private final SparkMax RightLiftmotor_leader = new SparkMax(ElevatorConstants.RightLiftmotorID,
            MotorType.kBrushless);
    
   
    private final RelativeEncoder rightMotoEncoder = RightLiftmotor_leader.getEncoder();

        // RightLiftmotor is our leader and LeftLiftmotor is our follower 
    private final DCMotor m_elevatorGearbox = DCMotor.getNEO(2);
    private final SparkMaxSim LeftsimMotor = new SparkMaxSim(RightLiftmotor_leader, m_elevatorGearbox); 

    private final ProfiledPIDController elevatorController = new ProfiledPIDController(ElevatorConstants.elevatorKp,
            ElevatorConstants.elevatorKi, ElevatorConstants.elevatorKd,
            new Constraints(ElevatorConstants.elevatorMaxVelocity, ElevatorConstants.elevatorMaxAcceleration));
    
            //Helps fight gravity on an elevator (Remember kG is important for holding weight)
    private final ElevatorFeedforward elevatorFeedforward = new ElevatorFeedforward(  
            ElevatorConstants.elevatorKs, ElevatorConstants.elevatorKg, ElevatorConstants.elevatorKV, ElevatorConstants.elevatorKa);

        // measuring elevator height with laser sensors 
    private final LaserCan m_elevatorLaserCan = new LaserCan(0);

   // Come back to skyler. Try to understand what this means.
    public Command runMotor(double speed){ 
        return runEnd(
                () -> setMotorSpeedSafe(speed),
                () -> RightLiftmotor_leader.set(0.0));
    }
    //Safety wrapper around motor speed so we don't keep driving into a pressed limit switch
    private void setMotorSpeedSafe(double speed) {
        boolean hitLowLimit = !m_limitSwitchLow.get();
        boolean hitTopLimit = !topLimitSwitch.get();

        if ((speed < 0.0 && hitLowLimit) || (speed > 0.0 && hitTopLimit)) {
            RightLiftmotor_leader.set(0.0);
        } else {
            RightLiftmotor_leader.set(speed);
        }
    }

    //Stores simulated height in millimeters in simulation
    private double m_simLaserCanDistanceMm  = 0.0; // added this. Don't know if it will work. Holds the fake laser height reading (in millimeters) while testing in simulation

    // periodic runs every ~20 ms in simulation. it sends the fake laser distance to SmartDashboard so you can watch it change
    @Override
    public void periodic() {
 if (RobotBase.isSimulation()) {
    SmartDashboard.putNumber("Elevator LaserCAN Sim (mm)", m_simLaserCanDistanceMm);
  }
}

    private final RegionOfInterest m_laserCanROI = new RegionOfInterest(0, 0, 16, 16);
    private final TimingBudget m_laserCanTimingBudget = TimingBudget.TIMING_BUDGET_20MS;
    private final Alert m_laserCanFailure = new Alert("LaserCAN failed to configure.",
            AlertType.kError);
    private final DigitalInput m_limitSwitchLow = new DigitalInput(9);
    private DIOSim m_limitSwitchLowSim = null;

    private ElevatorSim m_elevatorSim = null; // When the robot is not in the simulation
    
    // private final LaserCanSim m_elevatorLaserCanSim = new LaserCanSim(0);
    public OurElevatorSubsystem() {
        SparkMaxConfig config = new SparkMaxConfig();
        config.smartCurrentLimit(40).closedLoopRampRate(ElevatorConstants.elevatorRampRate);

        // This section is like the brakes on a car but for the elevator. So that we can control the elevators from just dropping.
        // Master and follwer for RnL motor -> (Jayden) 
        SparkMaxConfig leaderConfig = new SparkMaxConfig();
        leaderConfig
        .idleMode(com.revrobotics.spark.config.SparkBaseConfig.IdleMode.kBrake) // .id1eMode is the brakes for our elevator 
        .smartCurrentLimit(40) // limits power to 40 amps so the motor and wiring don't overheat
        .closedLoopRampRate(ElevatorConstants.elevatorRampRate); // puts the motor speed up a bit so the elevator doesn't jerk
        RightLiftmotor_leader.configure(
        leaderConfig,
        com.revrobotics.ResetMode.kResetSafeParameters,
        com.revrobotics.PersistMode.kPersistParameters);

        SparkMaxConfig followerConfig = new SparkMaxConfig();
        followerConfig
        .apply(leaderConfig)
        .follow(RightLiftmotor_leader, true);
        LeftLiftmotor.configure(
                followerConfig,
                com.revrobotics.ResetMode.kResetSafeParameters,
                com.revrobotics.PersistMode.kPersistParameters);
                // resets leftover motor settings safely, applies the new settings, and saves them even after power loss.

        // Sim setup 
        if (RobotBase.isSimulation()) {
            m_elevatorSim = new ElevatorSim(m_elevatorGearbox,
                    ElevatorConstants.kElevatorGearing,
                    ElevatorConstants.kElevatorCarrigeMass,
                    ElevatorConstants.kElevatorDrumRadius,
                    ElevatorConstants.kElevatorMinHeightMeters,
                     ElevatorConstants.kElevatorMaxHeightMeters,
                    true,
                    0.1,
                    0.02,
                    0.1);

            m_limitSwitchLowSim = new DIOSim(m_limitSwitchLow);//

            SmartDashboard.putData("Elevator Low limit Switch", m_limitSwitchLow);
        }
       
    }


      
 public void simulationPeriodic() {
        //set input(voltage)
        m_elevatorSim.setInput(LeftsimMotor.getAppliedOutput() * RoboRioSim.getVInVoltage());

        //update every 20 milliseconds
        m_elevatorSim.update(0.02); 

        double metersPerSec = m_elevatorSim.getVelocityMetersPerSecond();
        double drumRotationsPerSec =
        metersPerSec / (2.0 * Math.PI * ElevatorConstants.kElevatorDrumRadius);
        double motorRpm = drumRotationsPerSec * ElevatorConstants.kElevatorGearing * 60.0;

        LeftsimMotor.iterate(motorRpm, RoboRioSim.getVInVoltage(), 0.020); // Tells sim what RPM the motor is at 

        // simulation battery voltage based on current from the elevator 
        RoboRioSim.setVInVoltage(BatterySim.calculateDefaultBatteryLoadedVoltage(m_elevatorSim.getCurrentDrawAmps()));

       
         m_simLaserCanDistanceMm = m_elevatorSim.getPositionMeters() * 1000.0;  // Convert meters to millimeters for our simulated LaserCAN reading
         m_limitSwitchLowSim.setValue(!m_elevatorSim.hasHitLowerLimit()); // Updates simulated bottom limit switch when elevator reaches min height
 }

   // public double calculate(double velocity) {
      //  return calculate(velocity); <- Check later 


   

    private DigitalInput topLimitSwitch = new DigitalInput(0); // Top limit switch on DIO 0
    
    // These are just test variables while im stll learing. Kp is a pushiness number for fixing position errors later
    // targetPosition is a test goal height of 0.1 meters. Neither one actually runs the motor yet
    // Both don't run yet
    private static final double kp = 1.0;
    private double targetPosition = 0.1;


    // masterandslave = true ?

}
