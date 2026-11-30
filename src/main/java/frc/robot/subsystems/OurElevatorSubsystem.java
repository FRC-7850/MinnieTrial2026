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
    private final SparkMax RightLifmotor_leader = new SparkMax(ElevatorConstants.RightLiftmotorID,
            MotorType.kBrushless);
    
    private final SparkMaxSim LeftSimMotor = new SparkMaxSim(LeftLiftmotor, null);
    private final RelativeEncoder rightMotoEncoder = RightLifmotor_leader.getEncoder();

    private final DCMotor m_elevatorGearbox = DCMotor.getNEO(1);
    private final SparkMaxSim LeftsimMotor = new SparkMaxSim(LeftLiftmotor, m_elevatorGearbox);

    private final ProfiledPIDController elevatorController = new ProfiledPIDController(ElevatorConstants.elevatorKp,
            ElevatorConstants.elevatorKi, ElevatorConstants.elevatorKd,
            new Constraints(ElevatorConstants.elevatorMaxVelocity, ElevatorConstants.elevatorMaxAcceleration));
    private final ElevatorFeedforward elevatorFeedforward = new ElevatorFeedforward(ElevatorConstants.elevatorKs,
            ElevatorConstants.elevatorKg, ElevatorConstants.elevatorKV,
            ElevatorConstants.elevatorMaxAcceleration);

    private final LaserCan m_elevatorLaserCan = new LaserCan(0);
   
    public Command runMotor(double speed){
        return runOnce(() -> LeftLiftmotor.set(speed));
    }
    
    private double m_simLaserCanDistanceMm  = 0.0; // added this. Don't know if it will work. 

    // 3. Inside periodic()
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

        if (RobotBase.isSimulation()) {
            m_elevatorSim = new ElevatorSim(m_elevatorGearbox,
                    ElevatorConstants.kElevatorGearing,
                    ElevatorConstants.kElevatorCarrigeMass,
                    ElevatorConstants.kElevatorDrumRadius,
                    ElevatorConstants.kElevatorMaxHeightMeters,
                    ElevatorConstants.kElevatorMinHeightMeters,
                    true,
                    0.1,
                    0.02,
                    0.1);

            m_limitSwitchLowSim = new DIOSim(m_limitSwitchLow);//

            SmartDashboard.putData("Elevator Low limit Switch", m_limitSwitchLow);
        }
        //I am lost past here so I won't add more lines until I get it. 
    }


      
 public void simulationPeriodic() {
        //set input(voltage)
        m_elevatorSim.setInput(LeftSimMotor.getAppliedOutput() * RoboRioSim.getVInVoltage());

        //update-every 20 milliseconds
        m_elevatorSim.update(0.02); 

        double metersPerSec = m_elevatorSim.getVelocityMetersPerSecond();
        double drumRotationsPerSec =
        metersPerSec / (2.0 * Math.PI * ElevatorConstants.kElevatorDrumRadius);
        double motorRpm = drumRotationsPerSec * ElevatorConstants.kElevatorGearing * 60.0;

        LeftsimMotor.iterate(motorRpm, RoboRioSim.getVInVoltage(), 0.020);

        RoboRioSim.setVInVoltage(BatterySim.calculateDefaultBatteryLoadedVoltage(m_elevatorSim.getCurrentDrawAmps()));

         m_simLaserCanDistanceMm = m_elevatorSim.getPositionMeters() * 1000.0;
 }

   // public double calculate(double velocity) {
      //  return calculate(velocity); <- Check later 


   

    private DigitalInput topLimitSwitch = new DigitalInput(0);

    private static final double kp = 1.0;
    private double targetPosition = 0.1;

    // masterandslave = true ?

}
