package frc.robot.Subsystem.Intake;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.IntakeConstants;

public class Intake extends SubsystemBase {

    private final IntakeIO io;
    private final IntakeIO.IntakeIOInputs inputs = new IntakeIO.IntakeIOInputs();

    public Intake(IntakeIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putBoolean("Intake/Deployed",           inputs.deployed);
        SmartDashboard.putBoolean("Intake/High Gear",          inputs.highGear);
        SmartDashboard.putBoolean("Intake/Compressor Running", inputs.compressorRunning);
        SmartDashboard.putNumber ("Intake/Compressor (A)",     inputs.compressorCurrent);
        SmartDashboard.putNumber ("Intake/Right (V)",          inputs.rightAppliedVolts);
        SmartDashboard.putNumber ("Intake/Left (V)",           inputs.leftAppliedVolts);
    }

    public void intakeBall()   { io.setRollerSpeed(IntakeConstants.INTAKE_SPEED); }
    public void ejectBall()    { io.setRollerSpeed(IntakeConstants.EJECT_SPEED);  }
    public void stopRollers()  { io.setRollerSpeed(0.0);                          }
    public void deploy()       { io.deploy();                                     }
    public void retract()      { io.retract();                                    }
    public void shiftHighGear(){ io.shiftHighGear();                              }
    public void shiftLowGear() { io.shiftLowGear();                               }

    public void deployAndRun()   { io.deploy();   intakeBall();  }
    public void retractAndStop() { io.retract();  stopRollers(); }

    public void toggleGear() {
        if (inputs.highGear) io.shiftLowGear();
        else io.shiftHighGear();
    }

    public void enableCompressor()  { io.enableCompressor();  }
    public void disableCompressor() { io.disableCompressor(); }

    public boolean isDeployed()          { return inputs.deployed;          }
    public boolean isHighGear()          { return inputs.highGear;          }
    public boolean isCompressorRunning() { return inputs.compressorRunning; }
}