package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

/**
 * Main.java — Do NOT add any code here.
 * WPILib uses this as the program entry point.
 */
public final class Main {
    private Main() {}

    public static void main(String[] args) {
        RobotBase.startRobot(Robot::new);
    }
}
