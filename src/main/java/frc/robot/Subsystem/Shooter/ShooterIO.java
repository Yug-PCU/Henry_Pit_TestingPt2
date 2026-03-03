package frc.robot.Subsystem.Shooter;

/**
 * ShooterIO
 *
 * Hardware-abstraction interface for the flywheel shooter.
 *
 * Hardware:
 *   ShooterEncoderSide → TalonSRX  CAN ID 3   (leader, CTRE Mag Encoder)
 *   ShooterFollower    → TalonSRX  CAN ID 12  (follower)
 *   Hood angle         → Double solenoid on PCM ID 0  (ch 6 up / ch 7 down)
 */
public interface ShooterIO {

    class ShooterIOInputs {
        public double  velocityRPM        = 0.0;
        public double  leaderAppliedVolts = 0.0;
        public double  leaderCurrentAmps  = 0.0;
        public double  leaderTempCelsius  = 0.0;
        public boolean hoodUp             = false;
    }

    /** Populate {@code inputs} with current hardware readings. */
    void updateInputs(ShooterIOInputs inputs);

    /**
     * Open-loop percent control of the flywheel.
     * @param percent  Motor output [-1, 1]
     */
    void setPercent(double percent);

    /**
     * Closed-loop velocity control (slot-0 PIDF on the TalonSRX).
     * @param targetRPM  Desired flywheel speed in RPM
     */
    void setVelocityRPM(double targetRPM);

    /** Raise the hood for a long/high shot. */
    void hoodUp();

    /** Lower the hood for a close/low shot. */
    void hoodDown();
}