package frc.robot.subsystems;

/*import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
*/
import edu.wpi.first.networktables.BooleanPublisher;
import edu.wpi.first.networktables.DoublePublisher;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
//import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
/*import frc.robot.Constants;
import frc.robot.Constants.ElevatorConstants;
import edu.wpi.first.wpilibj.Encoder;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.hal.EncoderJNI;
import edu.wpi.first.wpilibj2.command.PIDCommand;
*/

//two motors
    // shuffleboard info goes here - none currently
public class ElevatorSubsystem extends SubsystemBase {
        private final SparkMax LeftElevatorMotor = new SparkMax(20, null);
        private final SparkMax RightElevatorMotor = new SparkMax(22, null);


         private final DoublePublisher positionPub;
         private final DoublePublisher leftVelocityPub;
         private final DoublePublisher rightOutputPub;
         private final BooleanPublisher bottomSwitchPub;
        // private final double doubleOffset;
        //public double encoderOffset;
        private double encoderOffset = 0;
       // double eleSetpoint;
        //double maxEleSp = 0;
       // double minEleSp = 0;
       // double voltage = 0;
      
       // double encoderPID = 0;

       

        //public void ks (double  speed){
            //set motor speed (speed)
         //   elevatorFeedForward.(0);
       // }

        // shuffleboard here - limit switches
        //private ElevatorFeedforward elevatorFeedForward = new ElevatorFeedforward(ElevatorConstants.ks, ElevatorConstants.kg, ElevatorConstants.kv, ElevatorConstants.ka );
        //  {
        //     this(ks, kg, kv, ka);
        // }
                //Constants.kg,
               // Constants.kv, Constants.ka); 
        //private ProfiledPIDController elevatorPID = new ProfiledPIDController(ElevatorConstants.kp,
              // ElevatorConstants.ki, ElevatorConstants.kd, new TrapezoidProfile.Constraints(
                       // 130,
                     //  * 130));
                     //  * */
        //ProfiledPIDController: Controller here means mathematical control loop, creating the object elevatorPID
        //What a ProfiledPIDController Does: creates a Trapezoid Profile, this accerlerates up to max speed, and slows down before hitting target
        //what this does a whole: takes PID and plugs in your custom values (kp, ki, kd)
        //have to PID tune for correct values for kp ki and kd 
        
         

      //  public void zeroEleEncoder() {
            //encoderOffset = LeftElevatorMotor.getEncoder().getPosition();
       // }
       // */

    //     public void setKs(double ks) {
    //     this.ks = ks;
    // }

    //  public void setKg(double kg) {
    // this.kg = kg;
    // }

    //  public void setKv(double kv) {
    // this.kv = kv;
    // }

    //  public void setKa(double ka) {
    // this.ka = ka;
    // }

  

    // public double getEleEncoder(){
        //  return LeftElevatorMotor.getEncoder().getPosition() - encoderOffset;

    // }

      

        //public double getSpeedLeft() {
           // return LeftElevatorMotor.getEncoder().getVelocity();
    //    }

     //   public double getSpeedRight() {
            //return RightElevatorMotor.getAppliedOutput();
       // }

       
        
       // public void gotoPosition() {
           // calculatePID();
          //  LeftElevatorMotor.setVoltage(voltage);
           
            
      //  }

        //public void calculatePID() {
           // voltage = elevatorPID.calculate(getEleEncoder())
                   // + elevatorFeedForward.calculate(elevatorPID.getSetpoint().velocity);
      //  }

        //public void setAntiGravity() {
           // LeftElevatorMotor.setVoltage(Constants.ElevatorConstants.kg);
       // }


       //  public boolean AtGoal() {
            //return elevatorPID.atGoal(); 
      //   }
        

      //  public void RunElevator(double polarity) {
            // if((!topSwitch.isPressed() && polarity > 1) && (!bottomSwitch.isPressed() &&
            // polarity < 1)){
            // idk
          //  double speed = polarity * 0.5;

           // LeftElevatorMotor.set(speed);
           // ;
            // 
      //  }

        

       
        //run (3)
        //public void run (double  speed){
            //set motor speed (speed)
        //}
       // public void setSetpointButton(double goal) {
           /// elevatorPID.setGoal(goal);
          //  System.out.println("Run elevator to setpoint");
           // gotoPosition();
      //  }

      //  public Command Gotosetpoint(setSetpointButton) {
            //returnthis.runOnce(())
     //   }

       // public Command Manualjog (gotoPosition) {
           // return this.startEnd(() -> startgotoPosition(), () -> endMethod());
       // }

       // public Command HoldsPosition(setAntiGravity) {
            //return this.run(() -> setAntiGravity())
       // }

       // public Command ManualZero(calculatePID) {
            //return runOnce(());
       // }
       
        //go to setpoint runOnce(()
        //manual jog this.startEnd(() -> startMethod(), () -> endMethod())
        //anti-gravity/holds position this.run(() -> method()
        //manual zero

    

         public ElevatorSubsystem() {
        //creates editable boxes on smartdash board when robot turns on
        SparkMaxConfig leftConfig = new SparkMaxConfig();
        leftConfig
        .smartCurrentLimit(40)
        .idleMode(IdleMode.kBrake);
         SparkMaxConfig rightConfig = new SparkMaxConfig();
        rightConfig
                .smartCurrentLimit(40)
                .idleMode(IdleMode.kBrake)
                .follow(LeftElevatorMotor, false);
                 LeftElevatorMotor.configure(
                leftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        RightElevatorMotor.configure(
                rightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
                NetworkTable table = NetworkTableInstance.getDefault().getTable("Elevator");
                positionPub = table.getDoubleTopic("Position").publish();
                leftVelocityPub = table.getDoubleTopic("Left Velocity").publish();
                rightOutputPub = table.getDoubleTopic("Right Output").publish();
                bottomSwitchPub = table.getBooleanTopic("Bottom Limit Switch").publish();
       }

        public void runManual(double speed) {
        LeftElevatorMotor.set(speed);
        }

        public void stop() {
        LeftElevatorMotor.set(0);
        
    }

    public void zeroEncoder() {
        encoderOffset = LeftElevatorMotor.getEncoder().getPosition();
    }

      public double getPosition() {
        return LeftElevatorMotor.getEncoder().getPosition() - encoderOffset;
      }

       public boolean isAtBottom() {
        return LeftElevatorMotor.getReverseLimitSwitch().isPressed();
       }

        public Command moveUp() {
        return this.startEnd(() -> runManual(0.5), this::stop);
        }

        public Command moveDown() {
        return this.startEnd(() -> runManual(-0.5), this::stop);
        }

         public Command manualZero() {
        return this.runOnce(this::zeroEncoder);
         }

    @Override
    public void periodic() {
        if (isAtBottom()) {
            zeroEncoder();
        }

        positionPub.set(getPosition());
        leftVelocityPub.set(LeftElevatorMotor.getEncoder().getVelocity());
        rightOutputPub.set(RightElevatorMotor.getAppliedOutput());
        bottomSwitchPub.set(isAtBottom());
    }
}
    







       // SmartDashboard.putNumber("Tune kP", ElevatorConstants.kp);
       // SmartDashboard.putNumber("Tune kG", ElevatorConstants.kg);
       // SmartDashboard.putNumber("Test Setpoint", 0.0);
       // private final Elevator elevator = new Elevator();
       // private final SparkMax LeftElevatorleader  = new Sparkmax(ElevatorConstants.LeftElevatorMotor, MotorType.kBrushless)
       // private final SparkMax RightElevatorleader  = new Sparkmax(ElevatorConstants.RightElevatorleader, MotorType.kBrushless)
        


        // private final SparkMax leftfollower = new SparkMax(Constants.leftFollowerID, MotorType.kBrushless);
        //constructor
        //runs once when the robot is first turned out 
         
        
        

       /*  @Override
        public void periodic() {
           // turns.setDouble(getEleEncoder());
          //  turnRate.setDouble(RightElevatorMotor.getEncoder().getVelocity());
            gotoPosition();
        SmartDashboard.putNumber("Elevator Position", getEleEncoder());
        SmartDashboard.putNumber("Elevator Left Velocity", getSpeedLeft());
        SmartDashboard.putNumber("Elevator Voltage", voltage);
        SmartDashboard.putBoolean("Elevator At Goal", AtGoal());
        SmartDashboard.putBoolean("Bottom Limit Switch", LeftElevatorMotor.getReverseLimitSwitch().isPressed());
        //for smartdashboard, each call needs a text, which is what will display on elastic
        // and a value you want to display
        //can see during a match
         double liveKP = SmartDashboard.getNumber("Tune kP", ElevatorConstants.kp);
        double liveKG = SmartDashboard.getNumber("Tune kG", ElevatorConstants.kg);
        double liveSetpoint = SmartDashboard.getNumber("Test Setpoint", 0.0);
        elevatorPID.setP(liveKP);
        //shortcut to type in test numbers without having to redeploy code from VS code
        elevatorFeedForward = new ElevatorFeedforward(
        ElevatorConstants.ks, liveKG, ElevatorConstants.kv, ElevatorConstants.ka);
            if (LeftElevatorMotor.getReverseLimitSwitch().isPressed()) {
                zeroEleEncoder();
                // need to add reverse limit switch/limit switches
          
            }
         }
     
            */     
   
        
        
    

