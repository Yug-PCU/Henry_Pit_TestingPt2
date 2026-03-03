package frc.robot.Subsystem.Shooter;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.ShooterConstants;

/**
 * Shooter subsystem (outTake package).
 *
 * Two TalonSRX motors spin the flywheel:
 *   ShooterEncoderSide  CAN ID 3   (leader — CTRE Mag Encoder)
 *   ShooterFollower     CAN ID 12  (follower)
 *
 * A double solenoid on PCM ID 0 (ch 6 / 7) adjusts the hood angle.
 *
 * All hardware access is delegated to {@link ShooterIO}.
 */
public class Shooter extends SubsystemBase {

    private final ShooterIO             io;
    private final ShooterIO.ShooterIOInputs inputs = new ShooterIO.ShooterIOInputs();

    private double targetRPM = 0.0;

    public Shooter(ShooterIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putNumber ("Shooter/Velocity (RPM)", inputs.velocityRPM);
        SmartDashboard.putNumber ("Shooter/Target  (RPM)",  targetRPM);
        SmartDashboard.putNumber ("Shooter/Current (A)",    inputs.leaderCurrentAmps);
        SmartDashboard.putNumber ("Shooter/Temp    (°C)",   inputs.leaderTempCelsius);
        SmartDashboard.putBoolean("Shooter/Hood Up",        inputs.hoodUp);
        SmartDashboard.putBoolean("Shooter/At Speed",       isAtTargetRPM());
    }

    // ── Flywheel actions ──────────────────────────────────────────────────────

    /** Spin up to the default target RPM using closed-loop velocity control. */
    public void spinUp() {
        targetRPM = ShooterConstants.TARGET_RPM;
        io.setVelocityRPM(targetRPM);
    }

    /** Spin up to a custom RPM (for ranging). */
    public void spinUp(double rpm) {
        targetRPM = rpm;
        io.setVelocityRPM(rpm);
    }

    /** Open-loop percent output (useful for testing). */
    public void setPercent(double percent) {
        targetRPM = 0.0;
        io.setPercent(percent);
    }

    /** Let the flywheel coast to a stop. */
    public void stop() {
        targetRPM = 0.0;
        io.setPercent(0.0);
    }

    /** @return true when the flywheel is within tolerance of the target RPM. */
    public boolean isAtTargetRPM() {
        return targetRPM > 0.0
                && Math.abs(inputs.velocityRPM - targetRPM) < ShooterConstants.RPM_TOLERANCE;
    }

    // ── Hood actions ──────────────────────────────────────────────────────────
    public void hoodUp()   { io.hoodUp();   }
    public void hoodDown() { io.hoodDown(); }
    public boolean isHoodUp() { return inputs.hoodUp; }

    public double getCurrentRPM() { return inputs.velocityRPM; }
}