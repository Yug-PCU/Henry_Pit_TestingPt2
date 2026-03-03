package frc.robot.Subsystem.Climber;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;

import edu.wpi.first.wpilibj.DoubleSolenoid;
import edu.wpi.first.wpilibj.DoubleSolenoid.Value;
import edu.wpi.first.wpilibj.PneumaticsModuleType;

import frc.robot.Constants.ClimberConstants;
import frc.robot.Constants.PneumaticsConstants;

/**
 * ClimberIOVictorSPX
 *
 * Real-hardware implementation.
 *
 *   ClimberRight → VictorSPX  CAN ID 7
 *   ClimberLeft  → VictorSPX  CAN ID 8
 *   Hook solenoid → PCM ID 0, ch 4 (engage) / ch 5 (release)
 */
public class ClimberIOVictorSPX implements ClimberIO {

    private final VictorSPX      climberRight;
    private final VictorSPX      climberLeft;
    private final DoubleSolenoid hookSolenoid;

    private boolean hookIsEngaged = false;

    public ClimberIOVictorSPX() {
        climberRight = new VictorSPX(ClimberConstants.CLIMBER_RIGHT_CAN_ID);
        climberLeft  = new VictorSPX(ClimberConstants.CLIMBER_LEFT_CAN_ID);
        hookSolenoid = new DoubleSolenoid(
                PneumaticsConstants.PCM_CAN_ID,
                PneumaticsModuleType.CTREPCM,
                ClimberConstants.SOLENOID_FORWARD,
                ClimberConstants.SOLENOID_REVERSE);

        // ── VictorSPX configuration ───────────────────────────────────────
        climberRight.configFactoryDefault();
        climberLeft.configFactoryDefault();

        climberRight.setInverted(ClimberConstants.RIGHT_INVERTED);
        climberLeft.setInverted(ClimberConstants.LEFT_INVERTED);

        // Brake keeps the robot at height when the operator releases the stick
        climberRight.setNeutralMode(NeutralMode.Brake);
        climberLeft.setNeutralMode(NeutralMode.Brake);

        // Default: hook released (safe for auto / start of match)
        releaseHook();
    }

    @Override
    public void updateInputs(ClimberIOInputs inputs) {
        inputs.rightAppliedVolts = climberRight.getMotorOutputPercent() * 12.0;
        inputs.leftAppliedVolts  = climberLeft.getMotorOutputPercent()  * 12.0;
        inputs.hookEngaged       = hookIsEngaged;
    }

    @Override
    public void setWinchSpeed(double percent) {
        climberRight.set(ControlMode.PercentOutput, percent);
        climberLeft.set(ControlMode.PercentOutput,  percent);
    }

    @Override
    public void engageHook() {
        hookSolenoid.set(Value.kForward);
        hookIsEngaged = true;
    }

    @Override
    public void releaseHook() {
        hookSolenoid.set(Value.kReverse);
        hookIsEngaged = false;
    }
}