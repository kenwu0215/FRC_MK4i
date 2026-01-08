// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;


/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public final static class DeviceID {

    public final static int Swerve_LF_turn = 1;
    public final static int Swerve_RF_turn = 2;
    public final static int Swerve_RR_turn = 3;
    public final static int Swerve_LR_turn = 4;

    public final static int Swerve_LF_drive = 5;
    public final static int Swerve_RF_drive = 6;
    public final static int Swerve_RR_drive = 7;
    public final static int Swerve_LR_drive = 8;

    public final static int CANcoder_LF = 9;
    public final static int CANcoder_RF = 10;
    public final static int CANcoder_RR = 11;
    public final static int CANcoder_LR = 12;

  }

  public final static class SwerveConstants {

    public static final double kSwerveWheelDistance_x = 0.758;// m
    public static final double kSwerveWheelDistance_y = 0.758;// m


    public static final SwerveDriveKinematics kinematics = new SwerveDriveKinematics(
      new Translation2d[] {
        new Translation2d(kSwerveWheelDistance_x/2.0, kSwerveWheelDistance_y/2.0),
        new Translation2d(kSwerveWheelDistance_x/2.0, -kSwerveWheelDistance_y/2.0),
        new Translation2d(-kSwerveWheelDistance_x/2.0, -kSwerveWheelDistance_y/2.0),
        new Translation2d(-kSwerveWheelDistance_x/2.0, kSwerveWheelDistance_y/2.0)
      }
    ); // LF RF RR LR
    
    public static final TalonFXConfiguration turnMotorConfig() {
      TalonFXConfiguration config = new TalonFXConfiguration();

      config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
      config.MotorOutput.NeutralMode = NeutralModeValue.Brake;

      config.Slot0.kP = 0.6;
      config.Slot0.kI = 1e-4;
      config.Slot0.kD = 0.3;

      return config;
    }

    public static final TalonFXConfiguration driveMotorConfig() {
      TalonFXConfiguration config = new TalonFXConfiguration();

      config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
      config.MotorOutput.NeutralMode = NeutralModeValue.Brake;

      
      config.Slot0.kP = 0.6;
      config.Slot0.kI = 1e-4;
      config.Slot0.kD = 0.3;

      return config;
    }
  }
}
