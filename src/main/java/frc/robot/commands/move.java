// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import java.util.function.Supplier;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Swervre;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class move extends Command {
  /** Creates a new move. */
  private Swervre swerve;
  private Supplier<Double> x, y, rx;
  public move(Swervre swerve, Supplier<Double> x,Supplier<Double> y,Supplier<Double> rx ) {
    // Use addRequirements() here to declare subsystem dependencies.
    this.swerve = swerve;

    this.x = x;
    this.y = y;
    this.rx = rx;

    addRequirements(swerve);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    swerve.Stop();
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    swerve.drive(x.get(), y.get(), rx.get(), true);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
