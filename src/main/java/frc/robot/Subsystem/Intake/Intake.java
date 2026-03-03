package frc.robot.Subsystem.Intake;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.IntakeConstants;

/**
 * Intake subsystem.
 *
 * Controls two VictorSPX roller motors, a double-solenoid deploy arm,
 * a pneumatic gearbox shifter, and the PCM compressor.
 *
 *   IntakeRight      CAN ID 6
 *   IntakeLeft       CAN ID 9
 *   Arm solenoid     PCM ID 0, ch 0 / 1
 *   Gearbox solenoid PCM ID 0, ch 2 (high) / 3 (low)
 *   Compressor       PCM ID 0 (auto pressure-switch control)
 *
 * All hardware access is delegated to {@link IntakeIO}.
 */
public class Intake extends SubsystemBase {

    private final IntakeIO             io;
    private final IntakeIO.IntakeIOInputs inputs = new IntakeIO.IntakeIOInputs();

    public Intake(IntakeIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putBoolean("Intake/Deployed",            inputs.deployed);
        SmartDashboard.putBoolean("Intake/High Gear",           inputs.highGear);
        SmartDashboard.putBoolean("Intake/Compressor Running",  inputs.compressorRunning);
        SmartDashboard.putNumber ("Intake/Compressor (A)",      inputs.compressorCurrent);
        SmartDashboard.putNumber ("Intake/Right (V)",           inputs.rightAppliedVolts);
        SmartDashboard.putNumber ("Intake/Left (V)",            inputs.leftAppliedVolts);
    }

    // ── Roller actions ────────────────────────────────────────────────────────

    /** Spin rollers inward to collect game pieces. */
    public void intakeBall() {
        io.setRollerSpeed(IntakeConstants.INTAKE_SPEED);
    }

    /** Reverse rollers to eject game pieces. */
    public void ejectBall() {
        io.setRollerSpeed(IntakeConstants.EJECT_SPEED);
    }

    /** Stop roller motors. */
    public void stopRollers() {
        io.setRollerSpeed(0.0);
    }

    // ── Arm actions ───────────────────────────────────────────────────────────

    /** Deploy the arm and spin rollers inward. */
    public void deployAndRun() {
        io.deploy();
        intakeBall();
    }

    /** Retract the arm and stop rollers. */
    public void retractAndStop() {
        io.retract();
        stopRollers();
    }

    public void deploy()  { io.deploy();  }
    public void retract() { io.retract(); }

    // ── Gearbox actions ───────────────────────────────────────────────────────

    /** Shift into high gear (fast driving). */
    public void shiftHighGear() { io.shiftHighGear(); }

    /** Shift into low gear (high torque / pushing). */
    public void shiftLowGear()  { io.shiftLowGear();  }

    /** Toggle between high and low gear. */
    public void toggleGear() {
        if (inputs.highGear) {
            io.shiftLowGear();
        } else {
            io.shiftHighGear();
        }
    }

    // ── Compressor actions ────────────────────────────────────────────────────

    /** Enable the compressor — it will auto-cycle based on the pressure switch. */
    public void enableCompressor()  { io.enableCompressor();  }

    /** Disable the compressor (e.g. to conserve power during climb). */
    public void disableCompressor() { io.disableCompressor(); }

    // ── State accessors ───────────────────────────────────────────────────────

    public boolean isDeployed()          { return inputs.deployed;          }
    public boolean isHighGear()          { return inputs.highGear;          }
    public boolean isCompressorRunning() { return inputs.compressorRunning; }
}