package frc.robot.Commands;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystems.Elevator.ElevatorSubsystem;

public class RaiseElevatorCommand extends Command{
    private final ElevatorSubsystem subsystem;
    
    public RaiseElevatorCommand(ElevatorSubsystem subsystem) {
    this.subsystem = subsystem;
    addRequirements(subsystem);
    }
    @Override
    public void initialize() {
        subsystem.autoElevatorSetPosition(0);
        subsystem.resetEncoders();
        SmartDashboard.putBoolean("isrunning", true);
    }
    @Override 
    public void execute() {
        subsystem.autoElevatorSetPosition(10);
    }
    @Override
    public void end(boolean interrupted) {
        subsystem.setMotorSpeed(0);
    }
    @Override
    public boolean isFinished() {
       return false;
    }
}
