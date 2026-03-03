package frc.robot.Subsystem.Conveyor;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.ConveyorConstants;

/**
 * Conveyor subsystem (outTake package).
 *
 * Controls:
 *   Conveyor    VictorSPX CAN ID 10  — belt feeding balls to the shooter
 *   MeterRoller VictorSPX CAN ID 11  — roller metering one ball at a time
 *
 * All hardware access is delegated to {@link ConveyorIO}.
 */
public class Conveyor extends SubsystemBase {

    private final ConveyorIO             io;
    private final ConveyorIO.ConveyorIOInputs inputs = new ConveyorIO.ConveyorIOInputs();

    public Conveyor(ConveyorIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putNumber("Conveyor/Belt (V)",       inputs.conveyorAppliedVolts);
        SmartDashboard.putNumber("Conveyor/MeterRoller (V)", inputs.meterRollerAppliedVolts);
    }

    // ── Public actions ────────────────────────────────────────────────────────

    /** Run both the conveyor and metering roller toward the shooter. */
    public void feed() {
        io.setConveyorSpeed(ConveyorConstants.CONVEYOR_SPEED);
        io.setMeterRollerSpeed(ConveyorConstants.METER_ROLLER_SPEED);
    }

    /** Reverse both to eject balls back through the intake. */
    public void reverse() {
        io.setConveyorSpeed(-ConveyorConstants.CONVEYOR_SPEED);
        io.setMeterRollerSpeed(-ConveyorConstants.METER_ROLLER_SPEED);
    }

    /** Stop both motors. */
    public void stop() {
        io.setConveyorSpeed(0.0);
        io.setMeterRollerSpeed(0.0);
    }

    /** Run only the conveyor belt (e.g. while waiting for the flywheel). */
    public void runConveyorOnly() {
        io.setConveyorSpeed(ConveyorConstants.CONVEYOR_SPEED);
        io.setMeterRollerSpeed(0.0);
    }

    /** Run only the metering roller (final feed pulse when flywheel is ready). */
    public void runMeterRollerOnly() {
        io.setConveyorSpeed(0.0);
        io.setMeterRollerSpeed(ConveyorConstants.METER_ROLLER_SPEED);
    }
}