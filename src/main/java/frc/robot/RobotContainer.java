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
import frc.robot.DriveTrain;

public class RobotContainer {

    private final CommandXboxController driver   = new CommandXboxController(Constants.DRIVER_CONTROLLER_PORT);
    private final CommandXboxController operator = new CommandXboxController(Constants.OPERATOR_CONTROLLER_PORT);

    private final DriveTrain driveTrain = new DriveTrain();
    private final Intake     intake     = new Intake(new IntakeIOVictorSPX());
    private final Climber    climber    = new Climber(new ClimberIOVictorSPX());
    private final Shooter    shooter    = new Shooter(new ShooterIOTalonSRX());
    private final Conveyor   conveyor   = new Conveyor(new ConveyorIOVictorSPX());

    public RobotContainer() {
        configureDefaultCommands();
        configureBindings();
    }

    private void configureDefaultCommands() {
        driveTrain.setDefaultCommand(
            Commands.run(() -> driveTrain.triggerDrive(driver.getRightTriggerAxis(), driver.getLeftTriggerAxis(), driver.getLeftX()), driveTrain)
        );

        intake.setDefaultCommand(
            Commands.run(intake::stopRollers, intake)
        );

        shooter.setDefaultCommand(
            Commands.run(shooter::stop, shooter)
        );
    }

    private void configureBindings() {

        // DRIVER
        driver.povLeft().onTrue(Commands.runOnce(intake::deploy, intake));
        driver.povRight().onTrue(Commands.runOnce(intake::retract, intake));
        driver.y().whileTrue(Commands.run(intake::intakeBall, intake));
        driver.x().whileTrue(Commands.run(intake::ejectBall, intake));
        driver.rightBumper().onTrue(Commands.runOnce(intake::shiftHighGear, intake));
        driver.leftBumper().onTrue(Commands.runOnce(intake::shiftLowGear, intake));

        // OPERATOR
        operator.rightTrigger(0.1)
            .whileTrue(Commands.run(shooter::spinUp, shooter))
            .onFalse(Commands.runOnce(shooter::stop, shooter));

        operator.leftTrigger(0.1)
            .whileTrue(Commands.run(() -> {
                if (shooter.isAtTargetRPM()) conveyor.feed();
                else conveyor.runConveyorOnly();
            }, conveyor))
            .onFalse(Commands.runOnce(conveyor::stop, conveyor));

        operator.y().onTrue(Commands.runOnce(shooter::hoodUp, shooter));
        operator.a().onTrue(Commands.runOnce(shooter::hoodDown, shooter));

        operator.rightBumper()
            .whileTrue(Commands.run(climber::climb, climber))
            .onFalse(Commands.runOnce(climber::stop, climber));

        operator.leftBumper()
            .whileTrue(Commands.run(climber::lower, climber))
            .onFalse(Commands.runOnce(climber::stop, climber));

        operator.start().onTrue(Commands.runOnce(climber::engageHook, climber));
        operator.back().onTrue(Commands.runOnce(climber::releaseHook, climber));

        operator.x()
            .whileTrue(Commands.run(conveyor::reverse, conveyor))
            .onFalse(Commands.runOnce(conveyor::stop, conveyor));
    }

    public Command getAutonomousCommand() {
        return Commands.print("No autonomous routine configured.");
    }

    public DriveTrain getDriveTrain() { return driveTrain; }
    public Intake     getIntake()     { return intake;     }
    public Climber    getClimber()    { return climber;    }
    public Shooter    getShooter()    { return shooter;    }
    public Conveyor   getConveyor()   { return conveyor;   }
}