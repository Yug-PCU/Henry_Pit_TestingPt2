package frc.robot.Subsystem.Intake;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;

import edu.wpi.first.wpilibj.Compressor;
import edu.wpi.first.wpilibj.DoubleSolenoid;
import edu.wpi.first.wpilibj.DoubleSolenoid.Value;
import edu.wpi.first.wpilibj.PneumaticsModuleType;

import frc.robot.Constants.IntakeConstants;
import frc.robot.Constants.PneumaticsConstants;

/**
 * IntakeIOVictorSPX
 *
 * Real-hardware implementation.
 *
 *   IntakeRight   → VictorSPX  CAN ID 6
 *   IntakeLeft    → VictorSPX  CAN ID 9
 *   Deploy piston → PCM ID 0, ch 0 (forward) / ch 1 (reverse)
 *   Gearbox       → PCM ID 0, ch 2 (high gear) / ch 3 (low gear)
 *   Compressor    → Auto-managed by PCM ID 0
 */
public class IntakeIOVictorSPX implements IntakeIO {

    private final VictorSPX      intakeRight;
    private final VictorSPX      intakeLeft;
    private final DoubleSolenoid deployPiston;
    private final DoubleSolenoid gearboxSolenoid;
    private final Compressor     compressor;

    private boolean isDeployed = false;
    private boolean isHighGear = false;

    public IntakeIOVictorSPX() {
        intakeRight      = new VictorSPX(IntakeConstants.INTAKE_RIGHT_CAN_ID);
        intakeLeft       = new VictorSPX(IntakeConstants.INTAKE_LEFT_CAN_ID);

        deployPiston = new DoubleSolenoid(
                PneumaticsConstants.PCM_CAN_ID,
                PneumaticsModuleType.CTREPCM,
                IntakeConstants.SOLENOID_FORWARD,
                IntakeConstants.SOLENOID_REVERSE);

        gearboxSolenoid = new DoubleSolenoid(
                PneumaticsConstants.PCM_CAN_ID,
                PneumaticsModuleType.CTREPCM,
                IntakeConstants.GEARBOX_HIGH_GEAR,
                IntakeConstants.GEARBOX_LOW_GEAR);

        compressor = new Compressor(
                PneumaticsConstants.PCM_CAN_ID,
                PneumaticsModuleType.CTREPCM);

        // ── VictorSPX configuration ───────────────────────────────────────
        intakeRight.configFactoryDefault();
        intakeLeft.configFactoryDefault();

        intakeRight.setInverted(IntakeConstants.RIGHT_INVERTED);
        intakeLeft.setInverted(IntakeConstants.LEFT_INVERTED);

        intakeRight.setNeutralMode(NeutralMode.Coast);
        intakeLeft.setNeutralMode(NeutralMode.Coast);

        // ── Default states ────────────────────────────────────────────────
        retract();       // arm in
        shiftLowGear();  // safe starting gear
        enableCompressor();
    }

    @Override
    public void updateInputs(IntakeIOInputs inputs) {
        inputs.rightAppliedVolts = intakeRight.getMotorOutputPercent() * 12.0;
        inputs.leftAppliedVolts  = intakeLeft.getMotorOutputPercent()  * 12.0;
        inputs.deployed          = isDeployed;
        inputs.highGear          = isHighGear;
        inputs.compressorRunning = compressor.isEnabled();
        inputs.compressorCurrent = compressor.getCurrent();
    }

    @Override
    public void setRollerSpeed(double percent) {
        intakeRight.set(ControlMode.PercentOutput, percent);
        intakeLeft.set(ControlMode.PercentOutput,  percent);
    }

    @Override
    public void deploy() {
        deployPiston.set(Value.kForward);
        isDeployed = true;
    }

    @Override
    public void retract() {
        deployPiston.set(Value.kReverse);
        isDeployed = false;
    }

    @Override
    public void shiftHighGear() {
        gearboxSolenoid.set(Value.kForward);
        isHighGear = true;
    }

    @Override
    public void shiftLowGear() {
        gearboxSolenoid.set(Value.kReverse);
        isHighGear = false;
    }

    @Override
    public void enableCompressor() {
        compressor.enableDigital(); // auto-cycles based on pressure switch
    }

    @Override
    public void disableCompressor() {
        compressor.disable();
    }
}