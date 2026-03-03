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

/**
 * ShooterIOTalonSRX
 *
 * Real-hardware implementation.
 *
 *   ShooterEncoderSide → TalonSRX  CAN ID 3   (leader, CTRE Mag Encoder 4096 CPR)
 *   ShooterFollower    → TalonSRX  CAN ID 12  (follows leader)
 *   Hood               → PCM ID 0, ch 6 (up) / ch 7 (down)
 *
 * Velocity unit conversions:
 *   TalonSRX native units = encoder counts / 100 ms
 *   1 RPM = (4096 counts/rev) / (600 units-per-minute/native) = 6.8267 native units
 */
public class ShooterIOTalonSRX implements ShooterIO {

    // CTRE Mag Encoder: 4096 counts/revolution
    private static final int    ENCODER_CPR    = 4096;
    // Native unit: counts / 100 ms.  RPM → native = CPR / 600
    private static final double RPM_TO_NATIVE  = ENCODER_CPR / 600.0;

    private final TalonSRX       leader;
    private final TalonSRX       follower;
    private final DoubleSolenoid hoodSolenoid;

    private boolean hoodIsUp = false;

    public ShooterIOTalonSRX() {
        leader   = new TalonSRX(ShooterConstants.ENCODER_SIDE_CAN_ID);
        follower = new TalonSRX(ShooterConstants.FOLLOWER_CAN_ID);

        hoodSolenoid = new DoubleSolenoid(
                PneumaticsConstants.PCM_CAN_ID,
                PneumaticsModuleType.CTREPCM,
                ShooterConstants.HOOD_SOLENOID_FORWARD,
                ShooterConstants.HOOD_SOLENOID_REVERSE);

        // ── Leader configuration ──────────────────────────────────────────
        TalonSRXConfiguration cfg = new TalonSRXConfiguration();
        cfg.primaryPID.selectedFeedbackSensor = FeedbackDevice.CTRE_MagEncoder_Relative;

        // Velocity PIDF slot 0
        cfg.slot0.kP = ShooterConstants.KP;
        cfg.slot0.kI = ShooterConstants.KI;
        cfg.slot0.kD = ShooterConstants.KD;
        cfg.slot0.kF = ShooterConstants.KF;

        leader.configAllSettings(cfg);
        leader.setInverted(ShooterConstants.ENCODER_SIDE_INVERTED);
        leader.setSensorPhase(true);   // flip if velocity reads negative when spinning forward
        leader.setNeutralMode(NeutralMode.Coast);

        // ── Follower configuration ────────────────────────────────────────
        follower.configFactoryDefault();
        follower.follow(leader);
        follower.setInverted(ShooterConstants.FOLLOWER_INVERTED);
        follower.setNeutralMode(NeutralMode.Coast);

        // Safe default hood position
        hoodDown();
    }

    @Override
    public void updateInputs(ShooterIOInputs inputs) {
        inputs.velocityRPM        = leader.getSelectedSensorVelocity() / RPM_TO_NATIVE;
        inputs.leaderAppliedVolts = leader.getMotorOutputVoltage();
        inputs.leaderCurrentAmps  = leader.getOutputCurrent();
        inputs.leaderTempCelsius  = leader.getTemperature();
        inputs.hoodUp             = hoodIsUp;
    }

    @Override
    public void setPercent(double percent) {
        leader.set(ControlMode.PercentOutput, percent);
    }

    @Override
    public void setVelocityRPM(double targetRPM) {
        leader.set(ControlMode.Velocity, targetRPM * RPM_TO_NATIVE);
    }

    @Override
    public void hoodUp() {
        hoodSolenoid.set(Value.kForward);
        hoodIsUp = true;
    }

    @Override
    public void hoodDown() {
        hoodSolenoid.set(Value.kReverse);
        hoodIsUp = false;
    }
}