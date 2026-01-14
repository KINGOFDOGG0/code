package frc.robot.Subsystems.Elevator;

import frc.robot.Constants.ElevatorConstants;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;



public class ElevatorSubsystem extends SubsystemBase{
    private final SparkMax m_motor;
    private final RelativeEncoder m_encoder;
    private final PIDController PIDController;


    public ElevatorSubsystem() {
        m_motor = new SparkMax(0, MotorType.kBrushless);
        m_encoder = m_motor.getEncoder();
        PIDController = new PIDController(0.3, 0.1, 0);
    }
    public void setMotorSpeed(double speed) {
        if(ElevatorConstants.kClampBatteryVoltageToMaxVoltage)
        {
            m_motor.setVoltage(Math.max(Math.min(speed, 1.0), -1.0) * ElevatorConstants.kMaxMotorVoltage);
        }
        else
        {
            m_motor.setVoltage(speed * ElevatorConstants.kMaxMotorVoltage);
        }
        

}
    public void autoElevatorSetPosition(double ElevatorHeightGoal) {
    double ElevatorHeight = getEncoderPosition();
    double appliedPower = (Math.max(Math.min(PIDController.calculate(ElevatorHeight, ElevatorHeightGoal) + ElevatorConstants.kGravityOpposition, 1.0), -1.0));
    double volts = appliedPower * ElevatorConstants.kMaxMotorVoltage;
    m_motor.setVoltage(volts);
    SmartDashboard.putNumber("ElevatorHeightGoal", ElevatorHeightGoal);

}
    @Override
    public void periodic() {
        SmartDashboard.putNumber("ElevatorPosition", getEncoderPosition());
    }
    public void resetEncoders() {
        m_encoder.setPosition(0);
    }
    
    public double getEncoderPosition() {
        
        return m_encoder.getPosition() * ElevatorConstants.kElevatorEncoderRot2Meters;
    }

    public double getEncoderVelocity() {

        return m_encoder.getVelocity() * ElevatorConstants.kElevatorEncoderRot2Meters;
    }

    public double getAppliedPower() {
        return m_motor.getAppliedOutput();
    }
}

