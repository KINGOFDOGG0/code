package frc.robot.Commands;

import java.util.function.DoubleSupplier;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.Elevator.ElevatorSubsystem;

public class ElevatorCommand extends Command{
    private final ElevatorSubsystem subsystem;
    private final ElevatorFeedforward FFController;
    private final PIDController PIDController;
    public double goalpoint;

    public ElevatorCommand(ElevatorSubsystem subsystem) {
        this.subsystem = subsystem;
        addRequirements(subsystem);
        FFController = new ElevatorFeedforward(0, 0, 0);
        PIDController = new PIDController(0, 0, 0);
        goalpoint = 10;
        
    }
    public void calculateSpeed() {
        double PIDVolts = PIDController.calculate(subsystem.getEncoderPosition(), goalpoint);
        double FFVolts = FFController.calculateWithVelocities(subsystem.getEncoderVelocity(), 0);

        subsystem.setMotorSpeed(PIDVolts+FFVolts);
    }

    @Override
    public void initialize() {
    }
    
    @Override 
    public void execute() {
        calculateSpeed();
    }
    
    @Override
    public void end(boolean interrupted) {}
    @Override
    public boolean isFinished() {
    return false;
    }
}
