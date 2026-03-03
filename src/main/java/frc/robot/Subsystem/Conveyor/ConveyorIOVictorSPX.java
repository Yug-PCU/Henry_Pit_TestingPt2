package frc.robot.Subsystem.Conveyor;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;

import frc.robot.Constants.ConveyorConstants;

/**
 * ConveyorIOVictorSPX
 *
 * Real-hardware implementation.
 *
 *   Conveyor    → VictorSPX  CAN ID 10
 *   MeterRoller → VictorSPX  CAN ID 11
 */
public class ConveyorIOVictorSPX implements ConveyorIO {

    private final VictorSPX conveyor;
    private final VictorSPX meterRoller;

    public ConveyorIOVictorSPX() {
        conveyor    = new VictorSPX(ConveyorConstants.CONVEYOR_CAN_ID);
        meterRoller = new VictorSPX(ConveyorConstants.METER_ROLLER_CAN_ID);

        conveyor.configFactoryDefault();
        meterRoller.configFactoryDefault();

        conveyor.setInverted(ConveyorConstants.CONVEYOR_INVERTED);
        meterRoller.setInverted(ConveyorConstants.METER_ROLLER_INVERTED);

        // Brake mode prevents balls from rolling back when belts stop
        conveyor.setNeutralMode(NeutralMode.Brake);
        meterRoller.setNeutralMode(NeutralMode.Brake);
    }

    @Override
    public void updateInputs(ConveyorIOInputs inputs) {
        inputs.conveyorAppliedVolts    = conveyor.getMotorOutputPercent()    * 12.0;
        inputs.meterRollerAppliedVolts = meterRoller.getMotorOutputPercent() * 12.0;
    }

    @Override
    public void setConveyorSpeed(double percent) {
        conveyor.set(ControlMode.PercentOutput, percent);
    }

    @Override
    public void setMeterRollerSpeed(double percent) {
        meterRoller.set(ControlMode.PercentOutput, percent);
    }
}