package frc.robot.Subsystem.Conveyor;

public interface ConveyorIO {

    class ConveyorIOInputs {
        public double conveyorAppliedVolts    = 0.0;
        public double meterRollerAppliedVolts = 0.0;
    }

    void updateInputs(ConveyorIOInputs inputs);
    void setConveyorSpeed(double percent);
    void setMeterRollerSpeed(double percent);
}