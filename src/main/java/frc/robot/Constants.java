package frc.robot;

/**
 * Constants.java
 * Central home for every hardware ID and tuning value used on the robot.
 *
 * Motor summary (14 total):
 *   PWM  – DriveTrain   : VictorSP  ×2   (PWM 0, 1)
 *   CAN  – Intake       : VictorSPX ×2   (IDs 6, 9)
 *   CAN  – Climber      : VictorSPX ×2   (IDs 7, 8)
 *   CAN  – Conveyor     : VictorSPX ×1   (ID  10)
 *   CAN  – MeterRoller  : VictorSPX ×1   (ID  11)
 *   CAN  – Shooter      : TalonSRX  ×2   (IDs 3, 12)
 *   CAN  – Agitator     : VictorSPX ×2   (IDs 4, 5)    ← fills remaining 4
 *   CAN  – GearPlacer   : VictorSPX ×2   (IDs 1, 2)
 *
 * Pneumatic summary (9 solenoid channels on PCM ID 0):
 *   Ch 0/1 → Intake deploy
 *   Ch 2/3 → Gear placer
 *   Ch 4/5 → Climber hook
 *   Ch 6/7 → Shooter hood
 *   Ch 8   → Gear release (single solenoid)
 */
public final class Constants {

    // ─── Driver Controllers ────────────────────────────────────────────────
    public static final int DRIVER_CONTROLLER_PORT   = 0;
    public static final int OPERATOR_CONTROLLER_PORT = 1;

    // ─── DriveTrain (PWM VictorSP) ────────────────────────────────────────
    public static final class DriveConstants {
        /** PWM channel — right-side VictorSP. */
        public static final int RIGHT_VICTOR_PWM = 0;
        /** PWM channel — left-side VictorSP. */
        public static final int LEFT_VICTOR_PWM  = 1;

        public static final boolean RIGHT_INVERTED = true;
        public static final boolean LEFT_INVERTED  = false;

        /** Slow-mode multiplier applied when the slow-mode button is held. */
        public static final double SLOW_MODE_FACTOR = 0.45;
        /** Deadband applied to joystick inputs to eliminate controller drift. */
        public static final double JOYSTICK_DEADBAND = 0.08;
    }

    // ─── Intake (VictorSPX — Phoenix 5 CAN) ──────────────────────────────
    public static final class IntakeConstants {
        public static final int INTAKE_RIGHT_CAN_ID = 6;   // VEX Robotics VictorSPX
        public static final int INTAKE_LEFT_CAN_ID  = 9;   // VEX Robotics VictorSPX

        public static final boolean RIGHT_INVERTED = false;
        public static final boolean LEFT_INVERTED  = true;

        public static final double INTAKE_SPEED = 0.8;
        public static final double EJECT_SPEED  = -0.8;

        // PCM solenoid channels — intake arm deploy
        public static final int SOLENOID_FORWARD = 0;
        public static final int SOLENOID_REVERSE = 1;

        // PCM solenoid channels — gearbox shifter
        public static final int GEARBOX_HIGH_GEAR = 2;
        public static final int GEARBOX_LOW_GEAR  = 3;
    }

    // ─── Climber (VictorSPX — Phoenix 5 CAN) ─────────────────────────────
    public static final class ClimberConstants {
        public static final int CLIMBER_RIGHT_CAN_ID = 7;  // VEX Robotics VictorSPX
        public static final int CLIMBER_LEFT_CAN_ID  = 8;  // VEX Robotics VictorSPX

        public static final boolean RIGHT_INVERTED = false;
        public static final boolean LEFT_INVERTED  = true;

        public static final double CLIMB_SPEED = 1.0;

        // PCM solenoid channels — climber hook lock
        public static final int SOLENOID_FORWARD = 4;
        public static final int SOLENOID_REVERSE  = 5;
    }

    // ─── Shooter (TalonSRX — CTR Electronics CAN) ────────────────────────
    public static final class ShooterConstants {
        /** Leader TalonSRX — has encoder attached. */
        public static final int ENCODER_SIDE_CAN_ID = 3;
        /** Follower TalonSRX. */
        public static final int FOLLOWER_CAN_ID     = 12;

        public static final boolean ENCODER_SIDE_INVERTED = false;
        public static final boolean FOLLOWER_INVERTED      = true;

        // Velocity PIDF — slot 0 on TalonSRX (CTRE Mag Encoder, 4096 CPR)
        public static final double KP = 0.15;
        public static final double KI = 0.0;
        public static final double KD = 1.0;
        public static final double KF = 0.048;

        public static final double TARGET_RPM    = 3800.0;
        public static final double RPM_TOLERANCE = 50.0;

        // PCM solenoid channels — shooter hood angle
        public static final int HOOD_SOLENOID_FORWARD = 6;
        public static final int HOOD_SOLENOID_REVERSE = 7;
    }

    // ─── Conveyor (VictorSPX — Phoenix 5 CAN) ────────────────────────────
    public static final class ConveyorConstants {
        public static final int CONVEYOR_CAN_ID     = 10; // VEX Robotics VictorSPX
        public static final int METER_ROLLER_CAN_ID = 11; // VEX Robotics VictorSPX

        public static final boolean CONVEYOR_INVERTED     = false;
        public static final boolean METER_ROLLER_INVERTED = false;

        public static final double CONVEYOR_SPEED     = 0.70;
        public static final double METER_ROLLER_SPEED = 0.60;
    }

    // ─── Pneumatics (CTR PCM — CAN ID 0) ─────────────────────────────────
    public static final class PneumaticsConstants {
        public static final int PCM_CAN_ID = 0;

        // Single solenoid gear release (channel 8)
        public static final int GEAR_RELEASE_CHANNEL = 8;
    }
}