package frc.robot.Subsystem.Shooter;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.ShooterConstants;

public class Shooter extends SubsystemBase {

    private final ShooterIO io;
    private final ShooterIO.ShooterIOInputs inputs = new ShooterIO.ShooterIOInputs();

    private double targetRPM = 0.0;

    public Shooter(ShooterIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putNumber ("Shooter/Velocity (RPM)", inputs.velocityRPM);
        SmartDashboard.putNumber ("Shooter/Target  (RPM)",  targetRPM);
        SmartDashboard.putNumber ("Shooter/Current (A)",    inputs.leaderCurrentAmps);
        SmartDashboard.putNumber ("Shooter/Temp    (C)",    inputs.leaderTempCelsius);
        SmartDashboard.putBoolean("Shooter/Hood Up",        inputs.hoodUp);
        SmartDashboard.putBoolean("Shooter/At Speed",       isAtTargetRPM());
    }

    public void spinUp()             { targetRPM = ShooterConstants.TARGET_RPM; io.setVelocityRPM(targetRPM); }
    public void spinUp(double rpm)   { targetRPM = rpm;                          io.setVelocityRPM(rpm);       }
    public void setPercent(double p) { targetRPM = 0.0;                          io.setPercent(p);             }
    public void stop()               { targetRPM = 0.0;                          io.setPercent(0.0);           }

    public boolean isAtTargetRPM() {
        return targetRPM > 0.0 && Math.abs(inputs.velocityRPM - targetRPM) < ShooterConstants.RPM_TOLERANCE;
    }

    public void hoodUp()   { io.hoodUp();   }
    public void hoodDown() { io.hoodDown(); }
    public boolean isHoodUp()      { return inputs.hoodUp;      }
    public double  getCurrentRPM() { return inputs.velocityRPM; }
}