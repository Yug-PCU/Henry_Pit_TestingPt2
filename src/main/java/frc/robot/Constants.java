package frc.robot;

public final class Constants {

    public static final int DRIVER_CONTROLLER_PORT   = 0;
    public static final int OPERATOR_CONTROLLER_PORT = 1;

    public static final class DriveConstants {
        public static final int RIGHT_VICTOR_PWM = 0;
        public static final int LEFT_VICTOR_PWM  = 1;

        public static final boolean RIGHT_INVERTED = true;
        public static final boolean LEFT_INVERTED  = false;

        public static final double SLOW_MODE_FACTOR  = 0.45;
        public static final double JOYSTICK_DEADBAND = 0.08;
    }

    public static final class IntakeConstants {
        public static final int INTAKE_RIGHT_CAN_ID = 6;
        public static final int INTAKE_LEFT_CAN_ID  = 9;

        public static final boolean RIGHT_INVERTED = false;
        public static final boolean LEFT_INVERTED  = true;

        public static final double INTAKE_SPEED = 0.8;
        public static final double EJECT_SPEED  = -0.8;

        public static final int SOLENOID_FORWARD  = 0;
        public static final int SOLENOID_REVERSE  = 1;
        public static final int GEARBOX_HIGH_GEAR = 2;
        public static final int GEARBOX_LOW_GEAR  = 3;
    }

    public static final class ClimberConstants {
        public static final int CLIMBER_RIGHT_CAN_ID = 7;
        public static final int CLIMBER_LEFT_CAN_ID  = 8;

        public static final boolean RIGHT_INVERTED = false;
        public static final boolean LEFT_INVERTED  = true;

        public static final double CLIMB_SPEED = 1.0;

        public static final int SOLENOID_FORWARD = 4;
        public static final int SOLENOID_REVERSE = 5;
    }

    public static final class ShooterConstants {
        public static final int ENCODER_SIDE_CAN_ID = 3;
        public static final int FOLLOWER_CAN_ID     = 12;

        public static final boolean ENCODER_SIDE_INVERTED = false;
        public static final boolean FOLLOWER_INVERTED     = true;

        public static final double KP = 0.15;
        public static final double KI = 0.0;
        public static final double KD = 1.0;
        public static final double KF = 0.048;

        public static final double TARGET_RPM    = 3800.0;
        public static final double RPM_TOLERANCE = 50.0;

        public static final int HOOD_SOLENOID_FORWARD = 6;
        public static final int HOOD_SOLENOID_REVERSE = 7;
    }

    public static final class ConveyorConstants {
        public static final int CONVEYOR_CAN_ID     = 10;
        public static final int METER_ROLLER_CAN_ID = 11;

        public static final boolean CONVEYOR_INVERTED     = false;
        public static final boolean METER_ROLLER_INVERTED = false;

        public static final double CONVEYOR_SPEED     = 0.70;
        public static final double METER_ROLLER_SPEED = 0.60;
    }

    public static final class PneumaticsConstants {
        public static final int PCM_CAN_ID           = 0;
        public static final int GEAR_RELEASE_CHANNEL = 8;
    }
}