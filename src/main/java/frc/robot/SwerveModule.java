// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VelocityDutyCycle;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import frc.robot.Constants.SwerveConstants;

/** Add your docs here. */
public class SwerveModule {
    private TalonFX drivemotor;
    private TalonFX turnMotor;
    private CANcoder encoder;

    private PIDController pid;
    
    public SwerveModule(final int driveID, final int turnID, final int encoderID) {
        drivemotor = new TalonFX(driveID);
        turnMotor = new TalonFX(turnID);
        encoder = new CANcoder(encoderID);
        pid = new PIDController(0.6,0.0,0.0);

        turnMotor.getConfigurator().apply(Constants.SwerveConstants.turnMotorConfig());
        drivemotor.getConfigurator().apply(SwerveConstants.driveMotorConfig());
    }

    public void stop() {
        drivemotor.set(0.0);
        turnMotor.set(0.0);
    }

    public double getAbsolutePosition() {
        return this.encoder.getAbsolutePosition(false).getValueAsDouble();
    }

    public double getAngle() {
        return this.getAbsolutePosition() * 360.0;
    }

    public Rotation2d getRadian() {
        return new Rotation2d(this.getAbsolutePosition() * Math.PI);
    }

    public void setState(SwerveModuleState state) {
        double error = state.angle.getRadians() - getRadian().getRadians();

        state.optimize(getRadian());
        state.cosineScale(getRadian());

        double turnoutput = pid.calculate(error);

        turnMotor.set(turnoutput);;
        drivemotor.set(state.speedMetersPerSecond);


    }


}
