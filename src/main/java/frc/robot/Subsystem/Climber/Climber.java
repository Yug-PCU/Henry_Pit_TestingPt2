package frc.robot.Subsystem.Climber;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.ClimberConstants;

/**
 * Climber subsystem.
 *
 * Controls two VictorSPX winch motors and a double-solenoid hook mechanism.
 *   ClimberRight CAN ID 7
 *   ClimberLeft  CAN ID 8
 *   Hook solenoid PCM ID 0, ch 4 / 5
 *
 * All hardware access is delegated to {@link ClimberIO}.
 */
public class Climber extends SubsystemBase {

    private final ClimberIO             io;
    private final ClimberIO.ClimberIOInputs inputs = new ClimberIO.ClimberIOInputs();

    public Climber(ClimberIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putBoolean("Climber/Hook Engaged", inputs.hookEngaged);
        SmartDashboard.putNumber ("Climber/Right (V)",    inputs.rightAppliedVolts);
        SmartDashboard.putNumber ("Climber/Left (V)",     inputs.leftAppliedVolts);
    }

    // ── Public actions ────────────────────────────────────────────────────────

    /** Wind the winch to climb the rope / bar. */
    public void climb() {
        io.setWinchSpeed(ClimberConstants.CLIMB_SPEED);
    }

    /** Reverse the winch to lower the robot. */
    public void lower() {
        io.setWinchSpeed(-ClimberConstants.CLIMB_SPEED);
    }

    /** Stop the winch (holds position due to Brake mode). */
    public void stop() {
        io.setWinchSpeed(0.0);
    }

    /** Lock the hook onto the bar. */
    public void engageHook()  { io.engageHook();  }

    /** Release the hook. */
    public void releaseHook() { io.releaseHook(); }

    public boolean isHookEngaged() { return inputs.hookEngaged; }
}