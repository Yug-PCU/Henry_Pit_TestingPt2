package frc.robot.Subsystem.Climber;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.ClimberConstants;

public class Climber extends SubsystemBase {

    private final ClimberIO io;
    private final ClimberIO.ClimberIOInputs inputs = new ClimberIO.ClimberIOInputs();

    public Climber(ClimberIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putBoolean("Climber/Hook Engaged", inputs.hookEngaged);
        SmartDashboard.putNumber ("Climber/Right (V)",    inputs.rightAppliedVolts);
        SmartDashboard.putNumber ("Climber/Left (V)",     inputs.leftAppliedVolts);
    }

    public void climb()        { io.setWinchSpeed(ClimberConstants.CLIMB_SPEED);  }
    public void lower()        { io.setWinchSpeed(-ClimberConstants.CLIMB_SPEED); }
    public void stop()         { io.setWinchSpeed(0.0);                           }
    public void engageHook()   { io.engageHook();                                 }
    public void releaseHook()  { io.releaseHook();                                }

    public boolean isHookEngaged() { return inputs.hookEngaged; }
}