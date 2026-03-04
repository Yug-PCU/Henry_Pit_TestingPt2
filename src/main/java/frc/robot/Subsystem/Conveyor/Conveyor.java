package frc.robot.Subsystem.Conveyor;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants.ConveyorConstants;

public class Conveyor extends SubsystemBase {

    private final ConveyorIO io;
    private final ConveyorIO.ConveyorIOInputs inputs = new ConveyorIO.ConveyorIOInputs();

    public Conveyor(ConveyorIO io) {
        this.io = io;
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
        SmartDashboard.putNumber("Conveyor/Belt (V)",        inputs.conveyorAppliedVolts);
        SmartDashboard.putNumber("Conveyor/MeterRoller (V)", inputs.meterRollerAppliedVolts);
    }

    public void feed() {
        io.setConveyorSpeed(ConveyorConstants.CONVEYOR_SPEED);
        io.setMeterRollerSpeed(ConveyorConstants.METER_ROLLER_SPEED);
    }

    public void reverse() {
        io.setConveyorSpeed(-ConveyorConstants.CONVEYOR_SPEED);
        io.setMeterRollerSpeed(-ConveyorConstants.METER_ROLLER_SPEED);
    }

    public void stop() {
        io.setConveyorSpeed(0.0);
        io.setMeterRollerSpeed(0.0);
    }

    public void runConveyorOnly()    { io.setConveyorSpeed(ConveyorConstants.CONVEYOR_SPEED);     io.setMeterRollerSpeed(0.0); }
    public void runMeterRollerOnly() { io.setConveyorSpeed(0.0); io.setMeterRollerSpeed(ConveyorConstants.METER_ROLLER_SPEED); }
}