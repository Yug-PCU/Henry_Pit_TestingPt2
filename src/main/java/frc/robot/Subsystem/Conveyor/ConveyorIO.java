package frc.robot.Subsystem.Conveyor;

/**
 * ConveyorIO
 *
 * Hardware-abstraction interface for the ball-feed conveyor and metering roller.
 *
 * Hardware:
 *   Conveyor    → VictorSPX  CAN ID 10  (VEX Robotics / Phoenix 5)
 *   MeterRoller → VictorSPX  CAN ID 11  (VEX Robotics / Phoenix 5)
 */
public interface ConveyorIO {

    class ConveyorIOInputs {
        public double conveyorAppliedVolts    = 0.0;
        public double meterRollerAppliedVolts = 0.0;
    }

    /** Populate {@code inputs} with current hardware readings. */
    void updateInputs(ConveyorIOInputs inputs);

    /**
     * Set conveyor belt speed.
     * @param percent  [-1, 1]; positive = toward shooter
     */
    void setConveyorSpeed(double percent);

    /**
     * Set metering roller speed.
     * @param percent  [-1, 1]; positive = feed forward
     */
    void setMeterRollerSpeed(double percent);
}