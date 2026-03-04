package frc.robot;

import edu.wpi.first.wpilibj.motorcontrol.VictorSP;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.DriveConstants;

public class DriveTrain extends SubsystemBase {

    private final VictorSP rightMotor;
    private final VictorSP leftMotor;

    public DriveTrain() {
        rightMotor = new VictorSP(DriveConstants.RIGHT_VICTOR_PWM);
        leftMotor  = new VictorSP(DriveConstants.LEFT_VICTOR_PWM);

        rightMotor.setInverted(DriveConstants.RIGHT_INVERTED);
        leftMotor.setInverted(DriveConstants.LEFT_INVERTED);
    }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Drive/Right %", rightMotor.get());
        SmartDashboard.putNumber("Drive/Left %",  leftMotor.get());
    }

    public void triggerDrive(double rightTrigger, double leftTrigger, double turn) {
        double throttle = rightTrigger - leftTrigger;
        turn = applyDeadband(turn);

        double right = throttle - turn;
        double left  = throttle + turn;

        double maxMag = Math.max(Math.abs(right), Math.abs(left));
        if (maxMag > 1.0) {
            right /= maxMag;
            left  /= maxMag;
        }

        rightMotor.set(right);
        leftMotor.set(left);
    }

    public void tankDrive(double rightPercent, double leftPercent, boolean slowMode) {
        rightPercent = applyDeadband(rightPercent);
        leftPercent  = applyDeadband(leftPercent);

        if (slowMode) {
            rightPercent *= DriveConstants.SLOW_MODE_FACTOR;
            leftPercent  *= DriveConstants.SLOW_MODE_FACTOR;
        }

        rightMotor.set(rightPercent);
        leftMotor.set(leftPercent);
    }

    public void tankDrive(double rightPercent, double leftPercent) {
        tankDrive(rightPercent, leftPercent, false);
    }

    public void stop() {
        rightMotor.set(0.0);
        leftMotor.set(0.0);
    }

    private double applyDeadband(double value) {
        return Math.abs(value) < DriveConstants.JOYSTICK_DEADBAND ? 0.0 : value;
    }
}