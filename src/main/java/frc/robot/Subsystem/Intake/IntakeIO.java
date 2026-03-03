package frc.robot.Subsystem.Intake;

/**
 * IntakeIO
 *
 * Hardware-abstraction interface for the ball-intake mechanism.
 *
 * Hardware:
 *   IntakeRight  → VictorSPX  CAN ID 6  (VEX Robotics / Phoenix 5)
 *   IntakeLeft   → VictorSPX  CAN ID 9  (VEX Robotics / Phoenix 5)
 *   Deploy arm   → Double solenoid on PCM ID 0  (ch 0 forward / ch 1 reverse)
 *   Gearbox      → Double solenoid on PCM ID 0  (ch 2 high  / ch 3 low)
 *   Compressor   → Auto-managed by PCM ID 0
 */
public interface IntakeIO {

    class IntakeIOInputs {
        public double  rightAppliedVolts = 0.0;
        public double  leftAppliedVolts  = 0.0;
        public boolean deployed          = false;
        public boolean highGear          = false;
        public boolean compressorRunning = false;
        public double  compressorCurrent = 0.0;
    }

    /** Populate {@code inputs} with current hardware readings. */
    void updateInputs(IntakeIOInputs inputs);

    /**
     * Spin both intake rollers at the requested percent output.
     * @param percent  Motor output [-1, 1]; positive = inward (collecting)
     */
    void setRollerSpeed(double percent);

    /** Extend the intake arm (deploy). */
    void deploy();

    /** Retract the intake arm. */
    void retract();

    /** Shift gearbox into high gear. */
    void shiftHighGear();

    /** Shift gearbox into low gear. */
    void shiftLowGear();

    /** Enable the compressor (closed-loop pressure switch control). */
    void enableCompressor();

    /** Disable the compressor. */
    void disableCompressor();
}