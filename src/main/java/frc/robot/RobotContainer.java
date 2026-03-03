package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

import frc.robot.Subsystem.Intake.Intake;
import frc.robot.Subsystem.Intake.IntakeIOVictorSPX;
import frc.robot.Subsystem.Climber.Climber;
import frc.robot.Subsystem.Climber.ClimberIOVictorSPX;
import frc.robot.Subsystem.Conveyor.Conveyor;
import frc.robot.Subsystem.Conveyor.ConveyorIOVictorSPX;
import frc.robot.Subsystem.Shooter.Shooter;
import frc.robot.Subsystem.Shooter.ShooterIOTalonSRX;

/**
 * RobotContainer
 *
 * Wires subsystems, IO layers, and controller bindings together.
 * All subsystem construction is done here so Robot.java stays minimal.
 *
 * ─── Controller layout ──────────────────────────────────────────────────────
 *
 * DRIVER  (port 0):
 *   Left Y       → Throttle (arcade drive forward / back)
 *   Right X      → Rotation (arcade drive turn)
 *   Left Bumper  → Slow mode (held)
 *   A            → Intake deploy + run
 *   B            → Intake retract + stop
 *
 * OPERATOR (port 1):
 *   Right Trigger → Spin up shooter to target RPM
 *   Left Trigger  → Feed conveyor + meter roller (shoot)
 *   Y             → Hood up
 *   A             → Hood down
 *   Right Bumper  → Climber up (held)
 *   Left Bumper   → Climber down (held)
 *   Start         → Engage climber hook
 *   Back          → Release climber hook
 *   X             → Eject intake
 * ────────────────────────────────────────────────────────────────────────────
 */
public class RobotContainer {

    // ── Controllers ───────────────────────────────────────────────────────────
    private final CommandXboxController driver   =
            new CommandXboxController(Constants.DRIVER_CONTROLLER_PORT);
    private final CommandXboxController operator =
            new CommandXboxController(Constants.OPERATOR_CONTROLLER_PORT);

    // ── Subsystems ────────────────────────────────────────────────────────────
    private final DriveTrain driveTrain = new DriveTrain();
    private final Intake     intake     = new Intake(new IntakeIOVictorSPX());
    private final Climber    climber    = new Climber(new ClimberIOVictorSPX());
    private final Shooter    shooter    = new Shooter(new ShooterIOTalonSRX());
    private final Conveyor   conveyor   = new Conveyor(new ConveyorIOVictorSPX());

    public RobotContainer() {
        configureDefaultCommands();
        configureBindings();
    }

    // ── Default commands (run when no other command requires the subsystem) ───

    private void configureDefaultCommands() {

        // Tank drive — left stick controls left side, right stick controls right side.
        // Left bumper activates slow mode.
        driveTrain.setDefaultCommand(
            Commands.run(() ->
                driveTrain.tankDrive(
                    -driver.getLeftY(),
                    -driver.getRightY(),
                     driver.leftBumper().getAsBoolean()
                ),
                driveTrain
            )
        );

        // Shooter idles at 0% when no button is held
        shooter.setDefaultCommand(
            Commands.run(shooter::stop, shooter)
        );
    }

    // ── Button bindings ────────────────────────────────────────────────────────

    private void configureBindings() {

        // ── DRIVER ────────────────────────────────────────────────────────────

        // A → deploy intake and run rollers (while held)
        driver.a()
            .whileTrue(Commands.run(intake::deployAndRun, intake))
            .onFalse(Commands.runOnce(intake::retractAndStop, intake));

        // B → retract intake immediately
        driver.b()
            .onTrue(Commands.runOnce(intake::retractAndStop, intake));

        // X → eject balls out through the intake
        driver.x()
            .whileTrue(Commands.run(intake::ejectBall, intake))
            .onFalse(Commands.runOnce(intake::stopRollers, intake));

        // ── OPERATOR ──────────────────────────────────────────────────────────

        // Right trigger → spin up flywheel to target RPM (while held)
        operator.rightTrigger(0.1)
            .whileTrue(Commands.run(shooter::spinUp, shooter))
            .onFalse(Commands.runOnce(shooter::stop, shooter));

        // Left trigger → feed balls when flywheel is ready (while held)
        operator.leftTrigger(0.1)
            .whileTrue(Commands.run(() -> {
                if (shooter.isAtTargetRPM()) {
                    conveyor.feed();
                } else {
                    conveyor.runConveyorOnly(); // stage balls, wait for speed
                }
            }, conveyor))
            .onFalse(Commands.runOnce(conveyor::stop, conveyor));

        // Y → hood up
        operator.y()
            .onTrue(Commands.runOnce(shooter::hoodUp, shooter));

        // A → hood down
        operator.a()
            .onTrue(Commands.runOnce(shooter::hoodDown, shooter));

        // Right bumper → climb (held)
        operator.rightBumper()
            .whileTrue(Commands.run(climber::climb, climber))
            .onFalse(Commands.runOnce(climber::stop, climber));

        // Left bumper → lower (held)
        operator.leftBumper()
            .whileTrue(Commands.run(climber::lower, climber))
            .onFalse(Commands.runOnce(climber::stop, climber));

        // Start → engage climber hook
        operator.start()
            .onTrue(Commands.runOnce(climber::engageHook, climber));

        // Back → release climber hook
        operator.back()
            .onTrue(Commands.runOnce(climber::releaseHook, climber));

        // X → reverse conveyor (unjam)
        operator.x()
            .whileTrue(Commands.run(conveyor::reverse, conveyor))
            .onFalse(Commands.runOnce(conveyor::stop, conveyor));
    }

    /**
     * Return the command to run during autonomous.
     * Replace the placeholder with your auto routine.
     */
    public Command getAutonomousCommand() {
        return Commands.print("No autonomous routine configured.");
    }

    // ── Accessors (for Robot.java) ────────────────────────────────────────────
    public DriveTrain getDriveTrain() { return driveTrain; }
    public Intake     getIntake()     { return intake;     }
    public Climber    getClimber()    { return climber;    }
    public Shooter    getShooter()    { return shooter;    }
    public Conveyor   getConveyor()   { return conveyor;   }
}