// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ClawSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class Runclaw extends Command {
  private final ClawSubsystem m_ClawSubsystem;
  private final double m_speed;

  /** Creates a new Runclaw. */
  public Runclaw(ClawSubsystem subsystem, double speed) {
    m_ClawSubsystem = subsystem;
    m_speed = speed;
    addRequirements(m_ClawSubsystem);
  }

  @Override
  public void initialize() {
  }

  @Override
  public void execute() {
    m_ClawSubsystem.runClaw(m_speed);
  }

  @Override
  public void end(boolean interrupted) {
   m_ClawSubsystem.runClaw(0);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
