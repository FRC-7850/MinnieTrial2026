package frc.robot.subsystems;

import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.FeedForwardConfig;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.ElevatorConstants;
import edu.wpi.first.wpilibj.Encoder;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.hal.EncoderJNI;
import edu.wpi.first.wpilibj2.command.PIDCommand;

//two motors

    // shuffleboard info goes here - none currently
public class ElevatorSubsystem extends SubsystemBase {
        private final SparkMax LeftElevatorMotor = new SparkMax(20, null);
        private final SparkMax RightElevatorMotor = new SparkMax(22, null);

        // private final double doubleOffset;
        public double encoderOffset;
        double eleSetpoint = 0;
        double maxEleSp = 0;
        double minEleSp = 0;
        double voltage = 0;
      
        double encoderPID = 0;

       

        //public void ks (double  speed){
            //set motor speed (speed)
         //   elevatorFeedForward.(0);
       // }

        // shuffleboard here - limit switches
        private ElevatorFeedforward elevatorFeedForward = new ElevatorFeedforward(ElevatorConstants.kv, ElevatorConstants.kv, ElevatorConstants.kv, ElevatorConstants.kv );
        //  {
        //     this(ks, kg, kv, ka);
        // }
                //Constants.kg,
               // Constants.kv, Constants.ka); 
        private ProfiledPIDController elevatorPID = new ProfiledPIDController(ElevatorConstants.kp,
               ElevatorConstants.ki, ElevatorConstants.kd, new TrapezoidProfile.Constraints(
                        130,
                        130));

        public void zeroEleEncoder() {
            encoderOffset = LeftElevatorMotor.getEncoder().getPosition();
        }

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

  

     public double getEleEncoder(){
          return LeftElevatorMotor.getEncoder().getPosition() - encoderOffset;
     }

        public double getSpeedLeft() {
            return LeftElevatorMotor.getEncoder().getVelocity();
        }

        public double getSpeedRight() {
            return RightElevatorMotor.getAppliedOutput();
        }

       
        
        public void gotoPosition() {
            calculatePID();
            LeftElevatorMotor.setVoltage(voltage);
           
            
        }

        public void calculatePID() {
            voltage = elevatorPID.calculate(getEleEncoder())
                    + elevatorFeedForward.calculate(elevatorPID.getSetpoint().velocity);
        }

        public void setAntiGravity() {
            LeftElevatorMotor.setVoltage(Constants.ElevatorConstants.kg);
        }


         public boolean AtGoal() {
            return elevatorPID.atGoal(); 
         }
        

        public void RunElevator(double polarity) {
            // if((!topSwitch.isPressed() && polarity > 1) && (!bottomSwitch.isPressed() &&
            // polarity < 1)){
            // idk
            double speed = polarity * 0.5;

            LeftElevatorMotor.set(speed);
            ;
            // 
        }

       // run(3)

        public void run (double  speed){
            //set motor speed (speed)
        }
        public void setSetpointButton(double goal) {
           /// elevatorPID.setGoal(goal);
            System.out.println("Run elevator to setpoint");
            gotoPosition();
        }

       public ElevatorSubsystem() {
         
           
        }

        @Override
        public void periodic() {
           // turns.setDouble(getEleEncoder());
          //  turnRate.setDouble(RightElevatorMotor.getEncoder().getVelocity());
            gotoPosition();

            if (LeftElevatorMotor.getReverseLimitSwitch().isPressed()) {
                zeroEleEncoder();
                // need to add reverse limit switch/limit switches
            }
        }
    }
