package frc.robot.Subsystem.Climber;

/**
 * ClimberIO
 *
 * Hardware-abstraction interface for the climbing mechanism.
 *
 * Hardware:
 *   ClimberRight → VictorSPX  CAN ID 7  (VEX Robotics / Phoenix 5)
 *   ClimberLeft  → VictorSPX  CAN ID 8  (VEX Robotics / Phoenix 5)
 *   Hook lock    → Double solenoid on PCM ID 0  (ch 4 forward / ch 5 reverse)
 */
public interface ClimberIO {

    class ClimberIOInputs {
        public double  rightAppliedVolts = 0.0;
        public double  leftAppliedVolts  = 0.0;
        public boolean hookEngaged       = false;
    }

    /** Populate {@code inputs} with current hardware readings. */
    void updateInputs(ClimberIOInputs inputs);

    /**
     * Drive both winch motors at the requested percent output.
     * @param percent  Motor output [-1, 1]; positive = wind up (climb)
     */
    void setWinchSpeed(double percent);

    /** Lock the hook mechanism onto the climbing bar. */
    void engageHook();

    /** Release the hook mechanism. */
    void releaseHook();
}