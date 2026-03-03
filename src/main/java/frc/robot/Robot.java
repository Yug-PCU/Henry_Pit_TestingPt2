package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

/**
 * Robot.java
 *
 * Entry point for the WPILib robot program.
 * Delegates all subsystem / command work to {@link RobotContainer}.
 */
public class Robot extends TimedRobot {

    private Command        autonomousCommand;
    private RobotContainer robotContainer;

    @Override
    public void robotInit() {
        robotContainer = new RobotContainer();
    }

    @Override
    public void robotPeriodic() {
        // Run the command scheduler every loop — this is what makes commands execute.
        CommandScheduler.getInstance().run();
    }

    // ── Disabled ──────────────────────────────────────────────────────────────

    @Override
    public void disabledInit() {}

    @Override
    public void disabledPeriodic() {}

    // ── Autonomous ────────────────────────────────────────────────────────────

    @Override
    public void autonomousInit() {
        autonomousCommand = robotContainer.getAutonomousCommand();
        if (autonomousCommand != null) {
            autonomousCommand.schedule();
        }
    }

    @Override
    public void autonomousPeriodic() {}

    // ── Teleop ────────────────────────────────────────────────────────────────

    @Override
    public void teleopInit() {
        // Cancel any lingering auto command when teleop starts
        if (autonomousCommand != null) {
            autonomousCommand.cancel();
        }
    }

    @Override
    public void teleopPeriodic() {}

    // ── Test ──────────────────────────────────────────────────────────────────

    @Override
    public void testInit() {
        CommandScheduler.getInstance().cancelAll();
    }

    @Override
    public void testPeriodic() {}
}