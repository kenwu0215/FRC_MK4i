// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.Pigeon2;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.SwerveModule;
import frc.robot.Constants.DeviceID;
import frc.robot.Constants.SwerveConstants;

public class Swervre extends SubsystemBase {
  /** Creates a new Swervre. */
  private SwerveModule LF_module;
  private SwerveModule RF_module;
  private SwerveModule RR_module;
  private SwerveModule LR_module;

  private Pigeon2 gyro;

  double init_angle;

  public Swervre() {

    gyro = new Pigeon2(13);
    
    gyro.reset();
    gyro.setYaw(0.0);

    init_angle = gyro.getYaw().getValueAsDouble() + ( DriverStation.getAlliance().isPresent() && DriverStation.getAlliance().get() == Alliance.Red ? 180: 0);

    // motor1 = new SparkMax(1,MotorType.kBrushed);
    LF_module = new SwerveModule(Constants.DeviceID.Swerve_LF_drive, DeviceID.Swerve_LF_turn, DeviceID.CANcoder_LF);
    RF_module = new SwerveModule(Constants.DeviceID.Swerve_RF_drive, DeviceID.Swerve_RF_turn, DeviceID.CANcoder_RF);
    RR_module = new SwerveModule(Constants.DeviceID.Swerve_RR_drive, DeviceID.Swerve_RR_turn, DeviceID.CANcoder_RR);
    LR_module = new SwerveModule(Constants.DeviceID.Swerve_LR_drive, DeviceID.Swerve_LR_turn, DeviceID.CANcoder_LR);

    
  }

  public void Stop() {
    LF_module.stop();
    RF_module.stop();
    RR_module.stop();
    LR_module.stop();
  }

  public Rotation2d getGyroAngle() {
    double angle = (gyro.getYaw(true).getValueAsDouble() - init_angle) %360.0; //amazing!!!
    if(angle > 180.0) angle -= 360.0;
    if(angle < -180) angle += 360.0;

    return Rotation2d.fromDegrees(angle);
  }

  public void drive(double x, double y, double rx, boolean gyroOn) {
    SwerveModuleState states[];
    if(gyroOn) {
      states = SwerveConstants.kinematics.toSwerveModuleStates(ChassisSpeeds.fromFieldRelativeSpeeds(
        new ChassisSpeeds(x, y, rx),getGyroAngle())); 
    }
    else {
      states = SwerveConstants.kinematics.toSwerveModuleStates(new ChassisSpeeds(x, y, rx));
    }

    LF_module.setState(states[0]);
    RF_module.setState(states[1]);
    RR_module.setState(states[2]);
    LR_module.setState(states[3]);
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("Gyro angle",getGyroAngle().getDegrees());
  }
}
