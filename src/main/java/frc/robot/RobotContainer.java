// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Commands.ControlElevatorCommand;
import frc.robot.Commands.RaiseElevatorCommand;
import frc.robot.Subsystems.Elevator.ElevatorSubsystem;

public class RobotContainer {
  private final ElevatorSubsystem m_subsystem = new ElevatorSubsystem();
  private final Joystick m_Joystick = new Joystick(0);
  // public final RaiseElevatorCommand raiseElevatorCommand;
  

  public RobotContainer() {
    configureBindings();
      m_subsystem.setDefaultCommand(new ControlElevatorCommand(m_subsystem, () -> -m_Joystick.getRawAxis(1)));
      // raiseElevatorCommand = new RaiseElevatorCommand(m_subsystem);
  }

  private void configureBindings() {}

}