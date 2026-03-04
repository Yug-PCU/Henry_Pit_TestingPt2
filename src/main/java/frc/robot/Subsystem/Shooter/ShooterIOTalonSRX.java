package frc.robot.Subsystem.Shooter;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.FeedbackDevice;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.TalonSRXConfiguration;
import edu.wpi.first.wpilibj.DoubleSolenoid;
import edu.wpi.first.wpilibj.DoubleSolenoid.Value;
import edu.wpi.first.wpilibj.PneumaticsModuleType;
import frc.robot.Constants.PneumaticsConstants;
import frc.robot.Constants.ShooterConstants;

public class ShooterIOTalonSRX implements ShooterIO {

    private static final int    ENCODER_CPR   = 4096;
    private static final double RPM_TO_NATIVE = ENCODER_CPR / 600.0;

    private final TalonSRX       leader;
    private final TalonSRX       follower;
    private final DoubleSolenoid hoodSolenoid;

    private boolean hoodIsUp = false;

    public ShooterIOTalonSRX() {
        leader       = new TalonSRX(ShooterConstants.ENCODER_SIDE_CAN_ID);
        follower     = new TalonSRX(ShooterConstants.FOLLOWER_CAN_ID);
        hoodSolenoid = new DoubleSolenoid(PneumaticsConstants.PCM_CAN_ID, 
                            PneumaticsModuleType.CTREPCM, 
                            ShooterConstants.HOOD_SOLENOID_FORWARD, 
                            ShooterConstants.HOOD_SOLENOID_REVERSE);

        TalonSRXConfiguration cfg = new TalonSRXConfiguration();
        cfg.primaryPID.selectedFeedbackSensor = FeedbackDevice.CTRE_MagEncoder_Relative;
        cfg.slot0.kP = ShooterConstants.KP;
        cfg.slot0.kI = ShooterConstants.KI;
        cfg.slot0.kD = ShooterConstants.KD;
        cfg.slot0.kF = ShooterConstants.KF;

        leader.configAllSettings(cfg);
        leader.setInverted(ShooterConstants.ENCODER_SIDE_INVERTED);
        leader.setSensorPhase(true);
        leader.setNeutralMode(NeutralMode.Coast);

        follower.configFactoryDefault();
        follower.follow(leader);
        follower.setInverted(ShooterConstants.FOLLOWER_INVERTED);
        follower.setNeutralMode(NeutralMode.Coast);

        hoodDown();
    }

    @Override
    public void updateInputs(ShooterIOInputs inputs) {
        inputs.velocityRPM        = leader.getSelectedSensorVelocity() / RPM_TO_NATIVE;
        inputs.leaderAppliedVolts = leader.getMotorOutputPercent() * leader.getBusVoltage();
        inputs.leaderCurrentAmps  = leader.getStatorCurrent();
        inputs.leaderTempCelsius  = leader.getTemperature();
        inputs.hoodUp             = hoodIsUp;
    }

    @Override public void setPercent(double percent)       { leader.set(ControlMode.PercentOutput, percent);                  }
    @Override public void setVelocityRPM(double targetRPM) { leader.set(ControlMode.Velocity, targetRPM * RPM_TO_NATIVE);     }
    @Override public void hoodUp()   { hoodSolenoid.set(Value.kForward); hoodIsUp = true;  }
    @Override public void hoodDown() { hoodSolenoid.set(Value.kReverse); hoodIsUp = false; }
}