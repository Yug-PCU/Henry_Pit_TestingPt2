package frc.robot;

import edu.wpi.first.wpilibj.motorcontrol.VictorSP;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.DriveConstants;

/**
 * DriveTrain subsystem — open-loop differential drive.
 *
 * Directly controls two PWM VictorSP motor controllers.
 *   Right side → PWM channel 0
 *   Left  side → PWM channel 1
 */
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
        SmartDashboard.putNumber("Drive/Right Output %", rightMotor.get());
        SmartDashboard.putNumber("Drive/Left Output %",  leftMotor.get());
    }

    // ── Drive methods ────────────────────────────────────────────────────────

    /**
     * Tank drive — left stick drives left side, right stick drives right side.
     *
     * @param rightPercent  Right-side output [-1, 1]; positive = forward
     * @param leftPercent   Left-side output  [-1, 1]; positive = forward
     * @param slowMode      When true, scales output by {@code SLOW_MODE_FACTOR}
     */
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

    /**
     * Tank drive overload without slow mode (useful for commands).
     */
    public void tankDrive(double rightPercent, double leftPercent) {
        tankDrive(rightPercent, leftPercent, false);
    }

    /** Stop all drive motors. */
    public void stop() {
        rightMotor.set(0.0);
        leftMotor.set(0.0);
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private double applyDeadband(double value) {
        return Math.abs(value) < DriveConstants.JOYSTICK_DEADBAND ? 0.0 : value;
    }
}